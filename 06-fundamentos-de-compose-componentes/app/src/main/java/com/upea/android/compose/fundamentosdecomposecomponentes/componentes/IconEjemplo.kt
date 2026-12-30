package com.upea.android.compose.fundamentosdecomposecomponentes.componentes

import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo
import androidx.compose.ui.tooling.preview.Preview

// @Preview("Icono: Basico", showBackground = true)
@Composable
fun IconBasico(){
    MarcoEjemplo("Icono: Basico") {
        Icon(Icons.Default.Person, contentDescription = "Favorito", tint = Color.Red)
    }
}

@Preview("Icono: Practico", showBackground = true)
@Composable
fun IconPractico(){
    MarcoEjemplo("Icono: Practico") {
        Row(){
            Icon(Icons.Default.Person, contentDescription = "Favorito", tint = Color.Red)
            Text("Contacto: Adalid Alanoca")
        }
    }
}