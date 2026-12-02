
package com.example.niqui.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.niqui.data.model.Account
import com.example.niqui.data.model.User
import com.example.niqui.ui.theme.Aqua
import com.example.niqui.ui.theme.Background
import com.example.niqui.ui.theme.DarkGreen
import com.example.niqui.ui.theme.LightAqua

private val ProfileBlack = Color(0xFF000000)
private val ProfileWhite = Color(0xFFFFFFFF)

@Composable
fun ProfileView(
    user: User,
    account: Account?,
    mensaje: String?,
    onBackClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    val clipboardManager = LocalClipboardManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBackClick) {
                Text("< Volver", color = ProfileBlack)
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "niqui.",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = DarkGreen
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Mi perfil",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = ProfileBlack
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Avatar
        Text(
            text = user.nombre.firstOrNull()?.uppercase() ?: "U",
            modifier = Modifier
                .size(75.dp)
                .clip(CircleShape)
                .background(LightAqua)
                .padding(15.dp),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = DarkGreen
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = user.nombre,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = ProfileBlack
        )

        Text(
            text = user.correo,
            fontSize = 14.sp,
            color = ProfileBlack
        )

        Spacer(modifier = Modifier.height(25.dp))

        // Account number card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = ProfileWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "MI NÚMERO DE CUENTA",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGreen
                )

                if (account != null) {
                    Text(
                        text = account.numeroCuenta,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Bold,
                        color = ProfileBlack
                    )

                    Text(
                        text = "Comparte este número para recibir transferencias.",
                        fontSize = 12.sp,
                        color = ProfileBlack
                    )

                    Button(
                        onClick = {
                            clipboardManager.setText(
                                AnnotatedString(account.numeroCuenta)
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Aqua,
                            contentColor = ProfileBlack
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Copiar número de cuenta",
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    Text(
                        text = mensaje ?: "No se pudo cargar el número de cuenta",
                        color = ProfileBlack,
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Personal information
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = ProfileWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Información personal",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfileBlack
                )

                ProfileDataItem("Nombre", user.nombre)
                ProfileDataItem("Correo electrónico", user.correo)
                ProfileDataItem("Identificador de usuario", user.id)
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = ProfileWhite)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Estado de la cuenta",
                    color = ProfileBlack,
                    fontWeight = FontWeight.Medium
                )

                Text(
                    text = if (account?.activa == true) "Activa" else "No disponible",
                    color = if (account?.activa == true) DarkGreen else ProfileBlack,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onLogoutClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Aqua,
                contentColor = ProfileBlack
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "Cerrar sesión",
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ProfileDataItem(
    label: String,
    value: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = ProfileBlack,
            fontWeight = FontWeight.Medium
        )

        Text(
            text = value,
            fontSize = 14.sp,
            color = ProfileBlack
        )
    }
}
