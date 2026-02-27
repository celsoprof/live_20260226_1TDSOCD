package br.com.fiap.imc_abr.ui.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import br.com.fiap.imc_abr.ui.telas.componentes.Cabecalho
import br.com.fiap.imc_abr.ui.telas.componentes.Formulario
import br.com.fiap.imc_abr.ui.telas.componentes.PainelResultado
import br.com.fiap.imc_abr.ui.theme.IMCABRTheme

@Composable
fun TelaInicial() {

    var imc = remember{
        mutableStateOf(0.0)
    }

    Column (
        modifier = Modifier
            .background(Color(0xFFEDE7EE))
            .fillMaxSize(),
        verticalArrangement = Arrangement.SpaceAround
    ){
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
