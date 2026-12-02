
package com.example.niqui.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

private val Background = Color(0xFFF3FAF8)
private val DarkGreen = Color(0xFF174B49)

@Composable
fun HomeScreen(
    onTransferClick: () -> Unit = {},
    onTransactionsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {
    val homeViewModel: HomeViewModel = viewModel()

    DisposableEffect(Unit) {
        homeViewModel.loadUser()
        onDispose {}
    }

    when {
        homeViewModel.cargando -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Background),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Color(0xFF24CDB5)
                )
            }
        }

        homeViewModel.mensaje != null -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Background)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = homeViewModel.mensaje
                        ?: "No se pudo cargar la información",
                    color = DarkGreen,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        else -> {
            HomeView(
                nombre = homeViewModel.nombre,
                saldo = homeViewModel.saldo,
                onTransferClick = onTransferClick,
                onTransactionsClick = onTransactionsClick,
                onProfileClick = onProfileClick,
                onLogoutClick = {
                    homeViewModel.logout(onLogoutClick)
                }
            )
        }
    }
}
