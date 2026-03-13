package br.com.fiap.imc_abr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.fiap.imc_abr.ui.telas.HomeScreen
import br.com.fiap.imc_abr.ui.telas.TelaHistorico
import br.com.fiap.imc_abr.ui.telas.TelaInicial
import br.com.fiap.imc_abr.ui.theme.IMCABRTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            IMCABRTheme {

                val controleDeNavegacao = rememberNavController()

                NavHost( // Contêiner
                    navController = controleDeNavegacao,
                    startDestination = "home"
                ){
                    composable(route = "home"){ HomeScreen(controleDeNavegacao) }
                    composable(route = "telaInicial"){ TelaInicial(controleDeNavegacao) }
                    composable(route = "telaHistorico"){ TelaHistorico(controleDeNavegacao) }
                }


            }
        }
    }
}
