package br.com.fiap.imc_abr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.com.fiap.imc_abr.ui.telas.TelaInicial
import br.com.fiap.imc_abr.ui.theme.IMCABRTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            IMCABRTheme {
                TelaInicial()
            }
        }
    }
}
