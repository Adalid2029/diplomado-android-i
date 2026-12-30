package com.upea.android.compose.fundamentosdecomposecomponentes.componentes

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

// @Preview("Button: Basico", showBackground = true)
@Composable
fun ButtonBasico(){
    MarcoEjemplo("Button: Basico") {
        var mensaje by remember { mutableStateOf("Sin pulsar") }
        Button(onClick = { mensaje = "Pulsado"}){
            Text("Presionar")
        }
        Text(mensaje)
    }
}

@Preview("Button: Practico", showBackground = true)
@Composable
fun ButtonPractico(){
    MarcoEjemplo("Button: Practico") {
        var comprado by remember { mutableStateOf(false) }
        Button(onClick = { comprado = true}, enabled = !comprado){
            Text("Confirmar compra")
        }
        Text(if(comprado) "Compra confirmada" else "Pendiente de confirmacion")
    }
}