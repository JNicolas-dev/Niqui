
package com.example.niqui.data.repository

import com.example.niqui.core.firebase.FirebaseProvider
import com.example.niqui.data.model.Account
import com.example.niqui.data.model.BankTransaction
import android.util.Log

class TransactionRepository {

    private val auth = FirebaseProvider.auth
    private val firestore = FirebaseProvider.firestore

    fun getAccountByNumber(
        numeroCuenta: String,
        onComplete: (Account?, String?) -> Unit
    ) {
        val currentUser = auth.currentUser

        Log.d("NIQUI_DEBUG", "Buscando cuenta: $numeroCuenta")
        Log.d("NIQUI_DEBUG", "Usuario autenticado: ${currentUser != null}")
        Log.d("NIQUI_DEBUG", "UID: ${currentUser?.uid}")

        if (currentUser == null) {
            onComplete(null, "No hay una sesión activa")
            return
        }

        firestore.collection("accounts")
            .whereEqualTo("numeroCuenta", numeroCuenta.trim())
            .limit(1)
            .get()
            .addOnSuccessListener { documents ->

                Log.d("NIQUI_DEBUG", "Consulta exitosa")
                Log.d("NIQUI_DEBUG", "Resultados: ${documents.size()}")

                if (!documents.isEmpty) {
                    val document = documents.documents[0]

                    val account = document.toObject(Account::class.java)
                        ?.copy(id = document.id)

                    onComplete(account, null)
                } else {
                    onComplete(null, "No se encontró la cuenta destinataria")
                }
            }
            .addOnFailureListener { error ->

                Log.e("NIQUI_DEBUG", "Error al buscar cuenta", error)

                onComplete(
                    null,
                    error.message ?: "Error al buscar la cuenta"
                )
            }
    }

    fun makeTransfer(
        recipientId: String,
        amount: Long,
        description: String,
        onComplete: (Boolean, String?) -> Unit
    ) {
        val senderId = auth.currentUser?.uid

        if (senderId == null) {
            onComplete(false, "No hay una sesión activa")
            return
        }

        if (senderId == recipientId) {
            onComplete(false, "No puedes transferirte a ti mismo")
            return
        }

        if (amount <= 0L) {
            onComplete(false, "El monto no es válido")
            return
        }

        val senderReference = firestore.collection("accounts")
            .document(senderId)

        val recipientReference = firestore.collection("accounts")
            .document(recipientId)

        val transactionReference = firestore.collection("transactions")
            .document()

        Log.d("NIQUI_TRANSFER", "Iniciando transferencia")
        Log.d("NIQUI_TRANSFER", "Origen: $senderId")
        Log.d("NIQUI_TRANSFER", "Destino: $recipientId")
        Log.d("NIQUI_TRANSFER", "Monto: $amount")

        firestore.runTransaction { transaction ->

            val senderDocument = transaction.get(senderReference)
            val recipientDocument = transaction.get(recipientReference)

            if (!senderDocument.exists() || !recipientDocument.exists()) {
                throw IllegalStateException("No se encontraron las cuentas")
            }

            val sender = senderDocument.toObject(Account::class.java)
                ?: throw IllegalStateException("Cuenta de origen inválida")

            val recipient = recipientDocument.toObject(Account::class.java)
                ?: throw IllegalStateException("Cuenta destinataria inválida")

            if (!sender.activa || !recipient.activa) {
                throw IllegalStateException("Una de las cuentas está inactiva")
            }

            if (sender.saldo < amount) {
                throw IllegalStateException("No tienes saldo suficiente")
            }

            val updatedSenderBalance = sender.saldo - amount
            val updatedRecipientBalance = recipient.saldo + amount

            transaction.update(
                senderReference,
                "saldo",
                updatedSenderBalance
            )

            transaction.update(
                recipientReference,
                "saldo",
                updatedRecipientBalance
            )

            val bankTransaction = BankTransaction(
                id = transactionReference.id,
                cuentaOrigenid = senderId,
                cuentaDestinoid = recipientId,
                tipo = "TRANSFERENCIA",
                monto = amount,
                estado = "COMPLETADO",
                fecha = System.currentTimeMillis(),
                descripcion = description
            )

            transaction.set(transactionReference, bankTransaction)

            true

        }.addOnSuccessListener {
            onComplete(true, "Transferencia realizada correctamente")
        }.addOnFailureListener { error ->
            Log.e("NIQUI_TRANSFER", "Falló la transferencia", error)
            onComplete(false, error.message)
        }
    }

    fun getTransactions(
        onComplete: (List<BankTransaction>?, String?) -> Unit
    ) {
        val userId = auth.currentUser?.uid

        if (userId == null) {
            onComplete(null, "No hay una sesión activa")
            return
        }

        val transactions = mutableListOf<BankTransaction>()

        var completedQueries = 0
        var hasError = false

        fun finishQuery() {
            completedQueries++

            if (completedQueries == 2 && !hasError) {
                val orderedTransactions =
                    transactions.sortedByDescending { it.fecha }

                onComplete(orderedTransactions, null)
            }
        }

        // Get sent transactions
        firestore.collection("transactions")
            .whereEqualTo("cuentaOrigenid", userId)
            .get()
            .addOnSuccessListener { documents ->

                transactions.addAll(
                    documents.documents.mapNotNull { document ->
                        document.toObject(BankTransaction::class.java)
                            ?.copy(id = document.id)
                    }
                )

                finishQuery()
            }
            .addOnFailureListener { error ->
                if (!hasError) {
                    hasError = true
                    onComplete(
                        null,
                        error.message ?: "Error al consultar transferencias enviadas"
                    )
                }
            }

        // Get received transactions
        firestore.collection("transactions")
            .whereEqualTo("cuentaDestinoid", userId)
            .get()
            .addOnSuccessListener { documents ->

                transactions.addAll(
                    documents.documents.mapNotNull { document ->
                        document.toObject(BankTransaction::class.java)
                            ?.copy(id = document.id)
                    }
                )

                finishQuery()
            }
            .addOnFailureListener { error ->
                if (!hasError) {
                    hasError = true
                    onComplete(
                        null,
                        error.message ?: "Error al consultar transferencias recibidas"
                    )
                }
            }
    }
}
