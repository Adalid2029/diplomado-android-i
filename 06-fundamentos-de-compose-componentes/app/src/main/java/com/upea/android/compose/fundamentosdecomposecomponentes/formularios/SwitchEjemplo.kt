package com.upea.android.compose.fundamentosdecomposecomponentes.formularios

import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "Switch: Práctico", showBackground = true)
@Composable
fun SwitchPractico() {
    MarcoEjemplo("Switch: Práctico") {
        var notificacionActivada by remember { mutableStateOf(true) }
        Text("Notificaciones")
        Switch(checked = notificacionActivada, onCheckedChange = { notificacionActivada = it })
        Text(if (notificacionActivada) "Notificaciones activadas" else "Notificaciones desactivadas")
    }
}