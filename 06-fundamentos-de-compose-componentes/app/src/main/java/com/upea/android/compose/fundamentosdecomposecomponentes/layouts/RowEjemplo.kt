package com.upea.android.compose.fundamentosdecomposecomponentes.layouts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview("Row: Practico", showBackground = true)
@Composable
fun RowPractico(){
    MarcoEjemplo("Row practico") {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
            Text("Zapatillas")
            Text("Nike Air")
            Text("150 Bs")
            Button(onClick = {}) {
                Text("Comprar")
            }
        }
    }
}