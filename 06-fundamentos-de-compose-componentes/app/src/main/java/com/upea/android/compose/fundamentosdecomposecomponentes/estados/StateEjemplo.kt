package com.upea.android.compose.fundamentosdecomposecomponentes.estados

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "State: Práctico", showBackground = true)
@Composable
fun StatePractico() {
    MarcoEjemplo("State: Práctico") {
        val disponible = remember { mutableStateOf(true) }
        Text(if (disponible.value) "Disponible" else "Agotado")
        Button(onClick = {disponible.value = !disponible.value}) {
            Text("Cambiar si esta disponible")
        }
    }
}