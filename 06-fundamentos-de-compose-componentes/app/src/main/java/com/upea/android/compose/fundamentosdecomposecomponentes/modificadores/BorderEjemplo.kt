package com.upea.android.compose.fundamentosdecomposecomponentes.modificadores

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "Border: Práctico", showBackground = true)
@Composable
fun BorderPractico() {
    MarcoEjemplo("Border: Práctico") {
        Text(
            "Código: POSGRADO-001",
            Modifier.border(
                1.dp, MaterialTheme.colorScheme.outline,
                RoundedCornerShape(8.dp)
                
            ).padding(12.dp)
        )

    }
}