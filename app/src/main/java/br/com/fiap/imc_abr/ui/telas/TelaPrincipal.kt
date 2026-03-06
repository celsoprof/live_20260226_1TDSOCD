package br.com.fiap.imc_abr.ui.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import br.com.fiap.imc_abr.ui.telas.componentes.Cabecalho
import br.com.fiap.imc_abr.ui.telas.componentes.Formulario
import br.com.fiap.imc_abr.ui.telas.componentes.PainelResultado
import br.com.fiap.imc_abr.ui.theme.IMCABRTheme

@Composable
fun TelaInicial(
    controleDeNavegacao: NavHostController = NavHostController(LocalContext.current)
) {

    var imc = remember{
        mutableStateOf(0.0)
    }

    Column (
        modifier = Modifier
            .background(Color(0xFFEDE7EE))
            .fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF9C27B0)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {
                    controleDeNavegacao.navigate("home")
                }
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowLeft,
                    contentDescription = "Botão Voltar",
                    tint = Color.White
                )

            }
            Text(
                text = "Dados do usuário",
                color = Color.White
            )
        }
        Cabecalho()
        Formulario(
            aoCalcular = {
                imc.value = it
            }
        )
        PainelResultado(imc.value)
    }

}

@Preview(showSystemUi = true)
@Composable
private fun TelaInicialPreview() {
    IMCABRTheme {
        TelaInicial()
    }
}
