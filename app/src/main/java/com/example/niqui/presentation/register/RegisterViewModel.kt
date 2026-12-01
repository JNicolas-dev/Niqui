package com.example.niqui.presentation.register

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.niqui.data.repository.UserRepository

class RegisterViewModel : ViewModel(){
    private val userRepository = UserRepository()
    var cargando by mutableStateOf (false)
        private set
    var mensaje by mutableStateOf<String?>(null)
        private set
    var registroExitoso by mutableStateOf(false)
        private set

    fun registerUser(
        nombre: String,
        correo: String,
        contrasena: String,
        confirmarContrasena: String
    ){
        mensaje = null
        registroExitoso = false

        if (nombre.isBlank() || correo.isBlank() ||
            contrasena.isBlank() || confirmarContrasena.isBlank()
        ){
            mensaje = "Todos los campos son obligatorios"
            return
        }
        if (contrasena != confirmarContrasena){
            mensaje = "Las contraseñas no coinciden"
            return
        }
        if (contrasena.length < 8){
            mensaje = "La contraseña debe tener minimo 8 caracteres"
            return
        }
        cargando = true

        userRepository.registerUser(
            nombre = nombre,
            correo = correo,
            contrasena = contrasena
        )  {exito, error ->
            cargando = false
            registroExitoso = exito
            mensaje = if (exito){
                "!Tcuenta ha sido creada correctamente¡"
            } else {
               error?: "Verifica los datos e intentalo nuevamente :("
            }
        }
    }

}