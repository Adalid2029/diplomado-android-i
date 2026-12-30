package com.upea.android.compose.fundamentosdecomposecomponentes.modificadores

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.upea.android.compose.fundamentosdecomposecomponentes.R
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "WidthHeigth: Práctico", showBackground = true)
@Composable
fun WidthHeightPractico() {
    MarcoEjemplo("WidthHeigth: Práctico") {
        Image(
            painterResource(R.drawable.androids),
            "Foto de android", Modifier
                .width(220.dp)
                .height(500.dp), contentScale = ContentScale.Fit
        )
    }
}