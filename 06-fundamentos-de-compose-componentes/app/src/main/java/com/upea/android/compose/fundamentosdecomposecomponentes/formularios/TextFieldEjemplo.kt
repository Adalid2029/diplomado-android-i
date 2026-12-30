package com.upea.android.compose.fundamentosdecomposecomponentes.formularios

import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "TextField: Práctico", showBackground = true)
@Composable
fun TextFieldPractico() {
    MarcoEjemplo("TextField: Práctico") {
        var nombre by remember { mutableStateOf("") }
        TextField(value = nombre,
            onValueChange = {
                nombre = it
            },
            label = { Text("Nombre completo")})
        Text(nombre)
    }
}