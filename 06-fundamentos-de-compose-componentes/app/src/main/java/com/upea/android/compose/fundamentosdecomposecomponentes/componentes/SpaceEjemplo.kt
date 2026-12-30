package com.upea.android.compose.fundamentosdecomposecomponentes.componentes


import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Preview("Image: Practico", showBackground = true)
@Composable
fun SpacePractico(){
    MarcoEjemplo("Space: Practico") {
        Text("Datos del estudiante")
        Text("Nombre: Daniel Agustini")
        Spacer(Modifier.height(20.dp).width(20.dp))
        Text("Carrera: Ingenieria de Sistemas")
    }
}