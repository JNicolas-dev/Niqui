
package com.example.niqui.presentation.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.niqui.data.repository.UserRepository
import com.example.niqui.data.repository.AccountRepository

class HomeViewModel : ViewModel() {

    private val userRepository = UserRepository()
    private val accountRepository = AccountRepository()

    var nombre by mutableStateOf("")
        private set

    var saldo by mutableStateOf(0L)
        private set

    var cargando by mutableStateOf(false)
        private set

    var mensaje by mutableStateOf<String?>(null)
        private set

    fun loadUser() {
        cargando = true
        mensaje = null

        userRepository.getCurrentUser { user, error ->

            if (user != null) {
                nombre = user.nombre

                accountRepository.createAccountIfMissing { account, accountError ->
                    cargando = false

                    if (account != null) {
                        saldo = account.saldo
                    } else {
                        mensaje = accountError
                            ?: "No se pudo cargar la cuenta"
                    }
                }

            } else {
                cargando = false
                mensaje = error ?: "No se pudo cargar el usuario"
            }
        }
    }

    fun logout(onLogoutComplete: () -> Unit) {
        userRepository.logoutUser()
        onLogoutComplete()
    }
}
