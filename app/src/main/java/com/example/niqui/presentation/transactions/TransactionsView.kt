
package com.example.niqui.presentation.transactions

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.niqui.data.model.BankTransaction
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Aqua = Color(0xFF24CDB5)
private val DarkGreen = Color(0xFF174B49)
private val Background = Color(0xFFF3FAF8)
private val TextDark = Color(0xFF263C3A)
private val TextGray = Color(0xFF718580)
private val LightAqua = Color(0xFFE1F7F1)
private val BorderColor = Color(0xFFE6EFEC)
private val ErrorColor = Color(0xFFB3261E)

@Composable
fun TransactionsView(
    transactions: List<BankTransaction>,
    userId: String,
    cargando: Boolean,
    mensaje: String?,
    onRefresh: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 22.dp, vertical = 24.dp)
    ) {
        // Encabezado
        Text(
            text = "niqui.",
            color = DarkGreen,
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Mis movimientos",
            color = DarkGreen,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Consulta las transferencias de tu cuenta.",
            color = TextGray,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Botón actualizar
        Button(
            onClick = onRefresh,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            enabled = !cargando,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Aqua,
                contentColor = DarkGreen
            )
        ) {
            Text(
                text = if (cargando) "Actualizando..." else "Actualizar movimientos",
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Historial",
            color = DarkGreen,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(14.dp))

        when {
            cargando -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator(color = Aqua)

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Cargando movimientos...",
                            color = TextGray
                        )
                    }
                }
            }

            mensaje != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "No pudimos cargar tus movimientos",
                            color = ErrorColor,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = mensaje,
                            color = TextGray,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = onRefresh,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Aqua,
                                contentColor = DarkGreen
                            )
                        ) {
                            Text("Intentar nuevamente")
                        }
                    }
                }
            }

            transactions.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Surface(
                            modifier = Modifier.size(70.dp),
                            shape = CircleShape,
                            color = LightAqua
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "↔",
                                    color = DarkGreen,
                                    fontSize = 32.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Aún no tienes movimientos",
                            color = DarkGreen,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Cuando realices o recibas una transferencia, aparecerá aquí.",
                            color = TextGray,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = transactions,
                        key = { it.id }
                    ) { transaction ->

                        val enviada =
                            transaction.cuentaOrigenid == userId

                        TransactionCard(
                            transaction = transaction,
                            enviada = enviada
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TransactionCard(
    transaction: BankTransaction,
    enviada: Boolean
) {
    val currencyFormat = NumberFormat.getCurrencyInstance(
        Locale("es", "CO")
    )

    val dateFormat = SimpleDateFormat(
        "dd MMM yyyy · hh:mm a",
        Locale("es", "CO")
    )

    val fecha = if (transaction.fecha > 0L) {
        dateFormat.format(Date(transaction.fecha))
    } else {
        "Fecha no disponible"
    }

    val titulo = if (enviada) {
        "Transferencia enviada"
    } else {
        "Transferencia recibida"
    }

    val importe = currencyFormat.format(transaction.monto)

    val colorImporte = if (enviada) {
        TextDark
    } else {
        Color(0xFF159D8B)
    }

    val simbolo = if (enviada) "↗" else "↙"

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    shape = CircleShape,
                    color = if (enviada) {
                        Color(0xFFF0F3F2)
                    } else {
                        LightAqua
                    }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = simbolo,
                            color = if (enviada) TextDark else DarkGreen,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = titulo,
                        color = DarkGreen,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = fecha,
                        color = TextGray,
                        fontSize = 12.sp
                    )
                }

                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = if (enviada) "-$importe" else "+$importe",
                        color = colorImporte,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = transaction.estado,
                        color = if (transaction.estado == "COMPLETADO") {
                            Color(0xFF159D8B)
                        } else {
                            TextGray
                        },
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(BorderColor)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Descripción",
                color = TextGray,
                fontSize = 11.sp
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = transaction.descripcion.ifBlank {
                    "Sin descripción"
                },
                color = TextDark,
                fontSize = 13.sp
            )
        }
    }
}
