package com.upea.android.compose.fundamentosdecomposecomponentes.componentes

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

// @Preview
@Composable
fun TextoBasico (){
    MarcoEjemplo("Text: Basico") {
        Text("Hola Android")
        Text("Bienvenidos")
    }
}

@Preview
@Composable
fun TextoPractico (){
    MarcoEjemplo("Text: Practico") {
        Text("Zapatillas deportivas", style = MaterialTheme.typography.titleLarge)
        Text("Precio: 150 Bs")
        Text("Disponible", color = MaterialTheme.colorScheme.secondary)
    }
}