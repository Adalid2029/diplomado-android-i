package com.upea.android.compose.fundamentosdecomposecomponentes.modificadores

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "Clickable: Práctico", showBackground = true)
@Composable
fun ClickablePractico() {
    MarcoEjemplo("Clickable: Práctico") {
        var elegido by remember { mutableStateOf(false) }
        Text(if (elegido) "Producto seleccionado" else "Seleccionar curso",
            Modifier.fillMaxWidth()
                .clickable{ elegido = !elegido}
                .padding(16.dp))
    }
}