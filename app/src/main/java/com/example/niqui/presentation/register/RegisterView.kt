
package com.example.niqui.presentation.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Aqua = Color(0xFF24CDB5)
private val DarkGreen = Color(0xFF174B49)
private val Background = Color(0xFFF3FAF8)
private val TextGray = Color(0xFF718580)
private val BorderColor = Color(0xFFDCEAE6)

@Composable
fun RegisterView(
    cargando: Boolean,
    mensaje: String?,
    onSubmit: (String, String, String, String) -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var confirmarContrasena by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "niqui.",
            color = DarkGreen,
            fontSize = 40.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Comienza a manejar tu dinero de otra manera.",
            color = TextGray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 3.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(22.dp)
            ) {
                Text(
                    text = "Crear cuenta",
                    color = DarkGreen,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Completa tus datos para registrarte en Niqui.",
                    color = TextGray,
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(24.dp))

                RegisterField(
                    title = "Nombre completo",
                    value = nombre,
                    placeholder = "Tu nombre",
                    onValueChange = { nombre = it }
                )

                Spacer(modifier = Modifier.height(16.dp))

                RegisterField(
                    title = "Correo electrónico",
                    value = correo,
                    placeholder = "ejemplo@correo.com",
                    onValueChange = { correo = it }
                )

                Spacer(modifier = Modifier.height(16.dp))

                RegisterField(
                    title = "Contraseña",
                    value = contrasena,
                    placeholder = "Crea una contraseña",
                    onValueChange = { contrasena = it },
                    isPassword = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                RegisterField(
                    title = "Confirmar contraseña",
                    value = confirmarContrasena,
                    placeholder = "Repite tu contraseña",
                    onValueChange = { confirmarContrasena = it },
                    isPassword = true
                )

                Spacer(modifier = Modifier.height(26.dp))

                Button(
                    onClick = {
                        onSubmit(
                            nombre.trim(),
                            correo.trim(),
                            contrasena,
                            confirmarContrasena
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    enabled = !cargando,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Aqua,
                        contentColor = DarkGreen
                    )
                ) {
                    if (cargando) {
                        CircularProgressIndicator(
                            color = DarkGreen,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text(
                            text = "Crear mi cuenta",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }

                if (mensaje != null) {
                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = mensaje,
                        color = Color(0xFFB3261E),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
private fun RegisterField(
    title: String,
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    isPassword: Boolean = false
) {
    Column {
        Text(
            text = title,
            color = DarkGreen,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(placeholder)
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            visualTransformation = if (isPassword) {
                PasswordVisualTransformation()
            } else {
                androidx.compose.ui.text.input.VisualTransformation.None
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Aqua,
                unfocusedBorderColor = BorderColor,
                focusedLabelColor = DarkGreen,
                cursorColor = Aqua
            )
        )
    }
}
