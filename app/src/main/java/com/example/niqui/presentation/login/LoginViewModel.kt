package com.example.niqui.presentation.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.niqui.data.repository.UserRepository

class LoginViewModel : ViewModel() {

    private val repository = UserRepository()

    var cargando by mutableStateOf(false)
        private set

    var mensaje by mutableStateOf<String?>(null)
        private set

    var loginSuccess by mutableStateOf(false)
        private set

    fun login(email: String, password: String, onSuccess:() -> Unit) {

        mensaje = null
        loginSuccess = false

        if (email.isBlank() || password.isBlank()) {
            mensaje = "Todos los campos son obligatorios"
            return
        }

        cargando = true

        repository.loginUser(email, password) { success, error ->

            cargando = false
            loginSuccess = success

            if(success){ onSuccess()}

            mensaje = if (success) {
                "Inicio de sesión exitoso"
            } else { "No se pudo iniciar sesión"
            }
        }
    }
}
