package com.upea.android.compose.fundamentosdecomposecomponentes.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "Padding Práctico", showBackground = true)
@Composable
fun PaddingPractico() {
    MarcoEjemplo("Padding: Práctico") {
        Column(Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(50.dp)) {
            Text("Ficha de producto")
            Text("Precio: 150 bs")
        }
    }
}