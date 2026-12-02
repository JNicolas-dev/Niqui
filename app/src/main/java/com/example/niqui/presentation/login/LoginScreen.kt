package com.example.niqui.presentation.login

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
@Composable

fun LoginScreen(onRegisterClick: () -> Unit,
                onLoginSuccess: () -> Unit            ){


    val loginViewModel: LoginViewModel = viewModel()

    LoginView(
        cargando = loginViewModel.cargando,
        mensaje = loginViewModel.mensaje,
        onSubmit = {correo, contrasena ->
            loginViewModel.login(correo , contrasena, onLoginSuccess)
        },
        onRegisterClick = onRegisterClick
    )
}