package com.example.niqui.presentation.register

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun RegisterScreen(){

    val registerViewModel: RegisterViewModel = viewModel()

    RegisterView(
        cargando = registerViewModel.cargando,
        mensaje = registerViewModel.mensaje,
        onSubmit = { nombre, correo, contrasena, confirmarContrasena ->
            registerViewModel.registerUser(
                nombre = nombre,
                correo = correo,
                contrasena = contrasena,
                confirmarContrasena = confirmarContrasena
            )
        }
    )
}