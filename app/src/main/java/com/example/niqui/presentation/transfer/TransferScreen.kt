package com.example.niqui.presentation.transfer

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
@Composable
fun TransferScreen(
    onBackClick: () -> Unit = {}
) {
    val transferViewModel: TransferViewModel = viewModel()

    TransferView(
        mensaje = transferViewModel.mensaje,
        cargando = transferViewModel.cargando,
        onContinue = { numeroCuenta: String, monto: String, descripcion: String ->
            transferViewModel.validateTransfer(
                numeroCuenta = numeroCuenta,
                monto = monto,
                descripcion = descripcion
            )
        }
    )
}