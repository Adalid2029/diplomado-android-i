package com.upea.android.compose.fundamentosdecomposecomponentes.formularios

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "Checkbox: Práctico", showBackground = true)
@Composable
fun CheckboxPractico() {
    MarcoEjemplo("Checkbox: Práctico") {
        var aceptado by remember { mutableStateOf(false) }
        Row() {
            Checkbox(checked = aceptado, onCheckedChange = {aceptado = it})
            Text("Acepta los terminos y condiciones de uso de la app")
        }
        Button(enabled = aceptado, onClick = {}) {
            Text("Continuar")
        }

    }
}