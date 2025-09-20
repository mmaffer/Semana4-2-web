package com.example.lab4ejercicio2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PantallaContadores()
        }
    }
}

@Composable
fun PantallaContadores() {
    var contador1 by remember { mutableStateOf(0) }
    var contador2 by rememberSaveable { mutableStateOf(0) }
    var bloqueado by rememberSaveable { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Contador bloqueable", fontSize = 22.sp)

        Spacer(modifier = Modifier.height(20.dp))

        // Ephemeral (remember)
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Ephemeral (remember): $contador1", modifier = Modifier.weight(1f))
            Button(
                onClick = { if (!bloqueado) contador1++ },
                enabled = !bloqueado,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3F51B5),
                    disabledContainerColor = Color.LightGray
                )
            ) {
                Text("+1")
            }
        }

        // Persistente (rememberSaveable)
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Persistente (rememberSaveable): $contador2", modifier = Modifier.weight(1f))
            Button(
                onClick = { if (!bloqueado) contador2++ },
                enabled = !bloqueado,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3F51B5),
                    disabledContainerColor = Color.LightGray
                )
            ) {
                Text("+1")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Botón central de bloqueo/desbloqueo
        Button(
            onClick = { bloqueado = !bloqueado },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF3F51B5)
            )
        ) {
            Text(if (bloqueado) "Desbloquear" else "Bloquear")
        }

        if (bloqueado) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Contador bloqueado",
                color = Color.Red
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Rota la pantalla y observa cuál contador se reinicia",
            fontSize = 14.sp,
            color = Color.DarkGray
        )
    }
}
