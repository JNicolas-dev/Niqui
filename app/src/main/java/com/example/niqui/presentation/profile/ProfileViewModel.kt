
package com.example.niqui.presentation.profile

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.niqui.data.model.Account
import com.example.niqui.data.model.User
import com.example.niqui.data.repository.AccountRepository
import com.example.niqui.data.repository.UserRepository

class ProfileViewModel : ViewModel() {

    private val userRepository = UserRepository()
    private val accountRepository = AccountRepository()

    var user by mutableStateOf<User?>(null)
        private set

    var account by mutableStateOf<Account?>(null)
        private set

    var cargando by mutableStateOf(false)
        private set

    var mensaje by mutableStateOf<String?>(null)
        private set

    fun loadProfile() {
        cargando = true
        mensaje = null

        userRepository.getCurrentUser { result, error ->
            if (result == null) {
                cargando = false
                mensaje = error ?: "No se pudo cargar el usuario"
                return@getCurrentUser
            }

            user = result

            accountRepository.createAccountIfMissing { resultAccount, accountError ->
                account = resultAccount
                cargando = false

                if (resultAccount == null) {
                    mensaje = accountError ?: "No se pudo cargar la cuenta"
                }
            }
        }
    }

    fun logout(onLogoutComplete: () -> Unit) {
        userRepository.logoutUser()
        onLogoutComplete()
    }
}
