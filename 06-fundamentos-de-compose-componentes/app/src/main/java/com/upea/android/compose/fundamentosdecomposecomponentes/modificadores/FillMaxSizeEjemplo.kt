package com.upea.android.compose.fundamentosdecomposecomponentes.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "FillMaxSize: Práctico", showBackground = true)
@Composable
fun FillMaxSizePractico() {
    MarcoEjemplo("FillMaxSize: Práctico") {
        Box(Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center) {
            Text("Bienvenido al curso de Android con Kotlin")
        }
    }
}