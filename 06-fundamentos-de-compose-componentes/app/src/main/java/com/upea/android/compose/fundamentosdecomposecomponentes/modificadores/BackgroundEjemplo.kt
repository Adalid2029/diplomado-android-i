package com.upea.android.compose.fundamentosdecomposecomponentes.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "Background: Práctico", showBackground = true)
@Composable
fun BackgroundPractico() {
    MarcoEjemplo("Background: Práctico") {
        Text("En stock", Modifier.background(Color(0xFF34eb9e))
            .padding(15.dp))

    }
}