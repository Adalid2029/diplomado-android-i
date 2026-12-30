package com.upea.android.compose.fundamentosdecomposecomponentes.estados

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "Remember: Práctico", showBackground = true)
@Composable
fun RememberPractico() {
    MarcoEjemplo("Remember: Práctico") {
        var cantidad by remember { mutableStateOf(1) }
        Text("Cantidad: $cantidad")
        Button(onClick = { cantidad++ }) { Text("Sumar") }
        Button(onClick = {cantidad = 1}) {Text("Reinciar") }

    }
}