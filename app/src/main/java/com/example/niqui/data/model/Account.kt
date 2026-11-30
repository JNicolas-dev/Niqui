package com.example.niqui.data.model

data class Account(
    val id: String = "",
    val userID: String = "",
    val numeroCuenta: String = "",
    val saldo: Long = 0L,
    val moneda: String = "COP",
    val activa: Boolean = true
)