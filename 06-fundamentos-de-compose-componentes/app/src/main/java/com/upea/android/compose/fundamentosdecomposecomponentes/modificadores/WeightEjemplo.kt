package com.upea.android.compose.fundamentosdecomposecomponentes.modificadores

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "Weight: Práctico", showBackground = true)
@Composable
fun WeightPractico() {
    MarcoEjemplo("Weight: Práctico") {
        var mensaje by remember { mutableStateOf("Elige una opción") }
        Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {

            OutlinedButton(
                onClick = { mensaje = "Cancelado" },
                modifier = Modifier.weight(1f)
            ) {
                Text("Cancelar")
            }
            Button(
                onClick = { mensaje = "Confirmado" },
                modifier = Modifier.weight(2f)
            ) {
                Text("Confirmar")
            }
        }
        Text(mensaje)
    }
}