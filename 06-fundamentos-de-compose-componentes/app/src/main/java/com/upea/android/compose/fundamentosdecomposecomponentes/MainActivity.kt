package com.upea.android.compose.fundamentosdecomposecomponentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.upea.android.compose.fundamentosdecomposecomponentes.estados.RememberPractico
import com.upea.android.compose.fundamentosdecomposecomponentes.estados.StatePractico
import com.upea.android.compose.fundamentosdecomposecomponentes.formularios.CheckboxPractico
import com.upea.android.compose.fundamentosdecomposecomponentes.formularios.RadioButtonPractico
import com.upea.android.compose.fundamentosdecomposecomponentes.formularios.SwitchPractico
import com.upea.android.compose.fundamentosdecomposecomponentes.formularios.TextFieldPractico
import com.upea.android.compose.fundamentosdecomposecomponentes.modificadores.BackgroundPractico
import com.upea.android.compose.fundamentosdecomposecomponentes.modificadores.BorderPractico
import com.upea.android.compose.fundamentosdecomposecomponentes.modificadores.ClickablePractico
import com.upea.android.compose.fundamentosdecomposecomponentes.modificadores.ClipPractico
import com.upea.android.compose.fundamentosdecomposecomponentes.modificadores.FillMaxSizePractico
import com.upea.android.compose.fundamentosdecomposecomponentes.modificadores.PaddingPractico
import com.upea.android.compose.fundamentosdecomposecomponentes.modificadores.SizePractico
import com.upea.android.compose.fundamentosdecomposecomponentes.modificadores.WeightPractico
import com.upea.android.compose.fundamentosdecomposecomponentes.modificadores.WidthHeightPractico
import com.upea.android.compose.fundamentosdecomposecomponentes.ui.theme.FundamentosDeComposeComponentesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FundamentosDeComposeComponentesTheme {
                Surface(
                    Modifier
                        .fillMaxSize()
                        .safeDrawingPadding(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 01. Componentes básicos
                    // TextoBasico()
                    // TextoPractico()
                    // ButtonBasico()
                    // ButtonPractico()
                    // IconBasico()
                    // IconPractico()
                    // ImageBasico()
                    // ImagePractico()
                    // SpacePractico()

                    // 02. Distribución
                    // RowPractico()
                    // ColumnPractico()
                    // BoxBasico()
                    // BoxPractico()

                    // 03. Modificadores
                    // PaddingPractico()
                    // SizePractico()
                    // WidthHeightPractico()
                    // FillMaxSizePractico()
                    // BackgroundPractico()
                    // BorderPractico()
                    // ClipPractico()
                    // WeightPractico()
                    // ClickablePractico()

                    // 04. Estados y eventos
                    // StatePractico()
                    // RememberPractico()

                    // 05. Formularios
                    // TextFieldPractico()
                    // CheckboxPractico()
                    // RadioButtonPractico()
                    SwitchPractico()

                }
            }
        }
    }

}

