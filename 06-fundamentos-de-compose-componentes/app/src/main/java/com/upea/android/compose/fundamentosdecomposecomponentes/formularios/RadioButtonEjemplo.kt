package com.upea.android.compose.fundamentosdecomposecomponentes.formularios

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo
import kotlinx.coroutines.selects.select

@Preview(name = "RadioButton: Práctico", showBackground = true)
@Composable
fun RadioButtonPractico() {
    MarcoEjemplo("RadioButton: Práctico") {
        var pago by remember { mutableStateOf("Efectivo") }
        listOf("Efectivo", "QR", "Tarjeta").forEach { metodo ->
            Row(verticalAlignment = Alignment.CenterVertically){
                RadioButton(selected = pago == metodo, onClick = { pago = metodo} )
                Text(metodo)
            }
        }
        Text("Método seleccionado $pago")
    }
}