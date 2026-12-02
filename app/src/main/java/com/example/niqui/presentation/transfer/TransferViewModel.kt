
package com.example.niqui.presentation.transfer

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.niqui.data.repository.TransactionRepository

class TransferViewModel : ViewModel() {

    private val transactionRepository = TransactionRepository()

    var mensaje by mutableStateOf<String?>(null)
        private set

    var cargando by mutableStateOf(false)
        private set

    fun validateTransfer(
        numeroCuenta: String,
        monto: String,
        descripcion: String
    ) {
        mensaje = null

        if (numeroCuenta.isBlank() || monto.isBlank()) {
            mensaje = "Completa los campos obligatorios"
            return
        }

        if (!numeroCuenta.all { it.isDigit() }) {
            mensaje = "El número de cuenta no es válido"
            return
        }

        val amount = monto.toLongOrNull()

        if (amount == null || amount <= 0L) {
            mensaje = "Ingresa un valor válido"
            return
        }

        if (descripcion.length > 100) {
            mensaje = "La descripción no puede superar 100 caracteres"
            return
        }

        cargando = true

        transactionRepository.getAccountByNumber(numeroCuenta) { account, error ->

            if (account == null) {
                cargando = false
                mensaje = error ?: "No se encontró el destinatario"
                return@getAccountByNumber
            }

            transactionRepository.makeTransfer(
                recipientId = account.id,
                amount = amount,
                description = descripcion
            ) { success, transferError ->

                cargando = false

                mensaje = if (success) {
                    "¡Transferencia realizada correctamente!"
                } else {
                    transferError ?: "No se pudo realizar la transferencia"
                }
            }
        }
    }
}
