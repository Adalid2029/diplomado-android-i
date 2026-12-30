package com.upea.android.compose.fundamentosdecomposecomponentes.modificadores

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.upea.android.compose.fundamentosdecomposecomponentes.R
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo

@Preview(name = "Clip: Práctico", showBackground = true)
@Composable
fun ClipPractico() {
    MarcoEjemplo("Clip: Práctico") {
        Image(painterResource(R.drawable.google_pixel),
            "Celular Google Pixel",
            Modifier.size(120.dp)
                .clip(RoundedCornerShape(100.dp)),
            contentScale = ContentScale.Crop
        )
    }
}