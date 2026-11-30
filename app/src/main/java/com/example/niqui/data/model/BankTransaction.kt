package com.example.niqui.data.model

data class BankTransaction(
    val id: String = "",
    val cuentaOrigenid: String? = null,
    val cuentaDestinoid: String? = null,
    val tipo: String = "",
    val monto: Long = 0L,
    val estado: String = "PENDING",
    val fecha: Long = 0L,
    val descripcion: String = ""
)