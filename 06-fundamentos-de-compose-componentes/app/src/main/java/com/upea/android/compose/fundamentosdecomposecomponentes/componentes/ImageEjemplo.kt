package com.upea.android.compose.fundamentosdecomposecomponentes.componentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.upea.android.compose.fundamentosdecomposecomponentes.comun.MarcoEjemplo
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.upea.android.compose.fundamentosdecomposecomponentes.R

// @Preview("Image: Basico", showBackground = true)
@Composable
fun ImageBasico(){
    MarcoEjemplo("Image: Basico") {
        Image(
            painter = painterResource(R.drawable.androids),
            contentDescription = "Ilustracion de una imagen",
            Modifier.fillMaxWidth().height(160.dp)
        )
    }
}

@Preview("Image: Practico", showBackground = true)
@Composable
fun ImagePractico(){
    MarcoEjemplo("Image: Practico") {
        Image(
            painter = painterResource(R.drawable.google_pixel),
            contentDescription = "Google Pixel",
            Modifier.fillMaxWidth().height(180.dp), contentScale = ContentScale.Fit
        )
        Text("Telefono: Google Pixel", style = MaterialTheme.typography.titleLarge)
        Text("10000 Bs")
    }
}