package com.upea.android.compose.fundamentosdecomposecomponentes.modificadores

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "Size Práctico", showBackground = true)
@Composable
fun SizePractico() {
    MarcoEjemplo("Size: Práctico") {
        Icon(Icons.Default.Person, "Favorito", Modifier.size(100.dp))
        Text("Perfil del estudiante")
    }
}