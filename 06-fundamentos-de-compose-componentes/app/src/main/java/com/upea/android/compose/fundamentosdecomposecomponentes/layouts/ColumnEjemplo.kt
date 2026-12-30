package com.upea.android.compose.fundamentosdecomposecomponentes.layouts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview("Column: Practico", showBackground = true)
@Composable
fun ColumnPractico(){
    MarcoEjemplo("Column practico") {
        Column(verticalArrangement = Arrangement.spacedBy(15.dp)){
            Text("Zapatillas")
            Text("Nike Air")
            Text("150 Bs")
            Button(onClick = {}) {
                Text("Comprar")
            }
        }
    }
}