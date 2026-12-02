
package com.example.niqui.presentation.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.niqui.ui.theme.Aqua

@Composable
fun ProfileScreen(
    onBackClick: () -> Unit,
    onLogoutSuccess: () -> Unit,
    profileViewModel: ProfileViewModel = viewModel()
) {
    DisposableEffect(Unit) {
        profileViewModel.loadProfile()
        onDispose { }
    }

    val user = profileViewModel.user
    val account = profileViewModel.account
    val cargando = profileViewModel.cargando
    val mensaje = profileViewModel.mensaje

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            cargando -> {
                CircularProgressIndicator(color = Aqua)
            }

            user != null -> {
                ProfileView(
                    user = user,
                    account = account,
                    mensaje = mensaje,
                    onBackClick = onBackClick,
                    onLogoutClick = {
                        profileViewModel.logout(onLogoutSuccess)
                    }
                )
            }

            else -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = mensaje ?: "No se pudo cargar el perfil",
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }
}
