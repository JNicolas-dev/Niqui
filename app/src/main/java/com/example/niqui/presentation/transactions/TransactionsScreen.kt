
package com.example.niqui.presentation.transfer

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.niqui.core.firebase.FirebaseProvider
import com.example.niqui.presentation.transactions.TransactionsView
@Composable
fun TransactionsScreen() {

    val transactionsViewModel: TransactionsViewModel = viewModel()

    val userId = FirebaseProvider.auth.currentUser?.uid ?: ""

    DisposableEffect(Unit) {
        transactionsViewModel.loadTransactions()
        onDispose {}
    }

    TransactionsView(
        transactions = transactionsViewModel.transactions,
        userId = userId,
        cargando = transactionsViewModel.cargando,
        mensaje = transactionsViewModel.mensaje,
        onRefresh = {
            transactionsViewModel.loadTransactions()
        }
    )
}
