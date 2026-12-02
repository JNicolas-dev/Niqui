
package com.example.niqui.data.repository

import com.example.niqui.core.firebase.FirebaseProvider
import com.example.niqui.data.model.Account

class AccountRepository {

    private val auth = FirebaseProvider.auth
    private val firestore = FirebaseProvider.firestore

    // Generate a unique numeric account number
    private fun generateAccountNumber(
        onComplete: (String?, String?) -> Unit
    ) {
        val number = (1000000000L..9999999999L).random().toString()

        firestore.collection("accounts")
            .whereEqualTo("numeroCuenta", number)
            .get()
            .addOnSuccessListener { documents ->
                if (documents.isEmpty) {
                    onComplete(number, null)
                } else {
                    generateAccountNumber(onComplete)
                }
            }
            .addOnFailureListener { error ->
                onComplete(null, error.message)
            }
    }

    // Create account
    fun createAccount(
        onComplete: (Boolean, String?) -> Unit
    ) {
        val uid = auth.currentUser?.uid

        if (uid == null) {
            onComplete(false, "No hay una sesión activa")
            return
        }

        val accountReference = firestore.collection("accounts")
            .document(uid)

        accountReference.get()
            .addOnSuccessListener { document ->

                if (document.exists()) {
                    onComplete(false, "El usuario ya tiene una cuenta")
                } else {
                    generateAccountNumber { accountNumber, error ->

                        if (accountNumber == null) {
                            onComplete(false, error)
                            return@generateAccountNumber
                        }

                        val account = Account(
                            id = uid,
                            userID = uid,
                            numeroCuenta = accountNumber,
                            saldo = 0L,
                            moneda = "COP",
                            activa = true
                        )

                        accountReference.set(account)
                            .addOnSuccessListener {
                                onComplete(true, null)
                            }
                            .addOnFailureListener { saveError ->
                                onComplete(false, saveError.message)
                            }
                    }
                }
            }
            .addOnFailureListener { error ->
                onComplete(false, error.message)
            }
    }

    // Get current user account
    fun getAccount(
        onComplete: (Account?, String?) -> Unit
    ) {
        val uid = auth.currentUser?.uid

        if (uid == null) {
            onComplete(null, "No hay una sesión activa")
            return
        }

        firestore.collection("accounts")
            .document(uid)
            .get()
            .addOnSuccessListener { document ->

                if (document.exists()) {
                    val account = document.toObject(Account::class.java)
                    onComplete(account, null)
                } else {
                    onComplete(null, "No se encontró la cuenta")
                }
            }
            .addOnFailureListener { error ->
                onComplete(null, error.message)
            }
    }

    // Create account if it does not exist
    fun createAccountIfMissing(
        onComplete: (Account?, String?) -> Unit
    ) {
        val uid = auth.currentUser?.uid

        if (uid == null) {
            onComplete(null, "No hay una sesión activa")
            return
        }

        val accountReference = firestore.collection("accounts")
            .document(uid)

        accountReference.get()
            .addOnSuccessListener { document ->

                if (document.exists()) {
                    val account = document.toObject(Account::class.java)
                    onComplete(account, null)

                } else {
                    generateAccountNumber { accountNumber, error ->

                        if (accountNumber == null) {
                            onComplete(null, error)
                            return@generateAccountNumber
                        }

                        val account = Account(
                            id = uid,
                            userID = uid,
                            numeroCuenta = accountNumber,
                            saldo = 0L,
                            moneda = "COP",
                            activa = true
                        )

                        accountReference.set(account)
                            .addOnSuccessListener {
                                onComplete(account, null)
                            }
                            .addOnFailureListener { saveError ->
                                onComplete(null, saveError.message)
                            }
                    }
                }
            }
            .addOnFailureListener { error ->
                onComplete(null, error.message)
            }
    }

    // Search account by account number
    fun getAccountByNumber(
        numeroCuenta: String,
        onComplete: (Account?, String?) -> Unit
    ) {
        firestore.collection("accounts")
            .whereEqualTo("numeroCuenta", numeroCuenta)
            .limit(1)
            .get()
            .addOnSuccessListener { documents ->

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
                onComplete(null, error.message)
            }
    }
}
