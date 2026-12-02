
package com.example.niqui.data.model

data class TransferConfirmation(
    val numeroCuenta: String = "",
    val nombreDestinatario: String = "",
    val monto: Long = 0L,
    val descripcion: String = ""
)
