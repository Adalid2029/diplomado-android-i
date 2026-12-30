package com.upea.android.compose.fundamentosdecomposecomponentes.layouts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.R
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo
import androidx.compose.ui.res.painterResource


// @Preview("Box: Basico", showBackground = true)
@Composable
fun BoxBasico(){
    MarcoEjemplo("Box Basico") {
        Box(Modifier.size(120.dp).background(Color(0xFFFFDE3F))){
            Text("Centro", Modifier.align(Alignment.Center))
            Text("A", Modifier.align(Alignment.TopEnd))
        }
    }
}
@Preview("Box: Practico", showBackground = true)
@Composable
fun BoxPractico(){
    MarcoEjemplo("Box practico") {
        Box(Modifier.fillMaxWidth().height(170.dp)){
            Image(
                painter = painterResource(com.upea.android.compose.fundamentosdecomposecomponentes.R.drawable.google_pixel),
                contentDescription = "Google Pixel",
                Modifier.fillMaxWidth().height(180.dp), contentScale = ContentScale.Fit
            )
            Text("-20%", Modifier.align(Alignment.TopEnd))
        }


    }
}