package com.upea.android.compose.fundamentos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.upea.android.compose.fundamentos.ui.theme._1FundamentosDeComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            _1FundamentosDeComposeTheme {
                Saludo(nombre = "Juan")
            }
        }
    }

    @Preview
    @Composable
    fun Saludo(nombre : String = "Android"){
        Text(text = "Hola $nombre")
    }

    // @Preview
    @Composable
    fun vistaPrevia(){
        Saludo("Upea")
    }
}
