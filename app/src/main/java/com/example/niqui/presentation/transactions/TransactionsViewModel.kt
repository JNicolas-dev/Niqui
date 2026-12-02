
package com.example.niqui.presentation.transfer

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.niqui.data.model.BankTransaction
import com.example.niqui.data.repository.TransactionRepository

class TransactionsViewModel : ViewModel() {

    private val transactionRepository = TransactionRepository()

    var transactions by mutableStateOf<List<BankTransaction>>(emptyList())
        private set

    var cargando by mutableStateOf(false)
        private set

    var mensaje by mutableStateOf<String?>(null)
        private set

    fun loadTransactions() {
        cargando = true
        mensaje = null

        transactionRepository.getTransactions { result, error ->
            cargando = false

            if (result != null) {
                transactions = result
            } else {
                mensaje = error ?: "No se pudieron cargar los movimientos"
            }
        }
    }
}
