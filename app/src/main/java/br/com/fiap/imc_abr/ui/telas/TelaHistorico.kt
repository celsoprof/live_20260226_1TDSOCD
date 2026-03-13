package br.com.fiap.imc_abr.ui.telas

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import br.com.fiap.imc_abr.repository.PesagemRepository
import br.com.fiap.imc_abr.ui.theme.IMCABRTheme

@Composable
fun TelaHistorico(controleDeNavegacao: NavHostController) {

    val context = LocalContext.current
    val pesagemRepository = PesagemRepository(context)
    val pesagens = pesagemRepository.listar()

    Box(
        modifier = Modifier.fillMaxSize()
    ){
        Column() {
            Text(text = "Histórico")
            Button(
                onClick = {
                    controleDeNavegacao.navigate("telaInicial")
                }
            ) { }
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(pesagens) {
                    Card(modifier = Modifier
                        .padding(bottom = 8.dp)
                        .fillMaxWidth()
                    ) {
                        Column(modifier = Modifier
                            .padding(16.dp)
                            .fillMaxSize()
                        ) {
                            Text(text = it.dataPesagem)
                            Text(text = it.peso.toString())
                            Text(text = it.altura.toString())
                            Text(text = it.imc.toString())
                            Text(text = it.classificacao)
                        }
                    }
                }
            }
        }
    }

}

@Preview(showSystemUi = true)
@Composable
private fun TelaHistoricoPreview() {
    IMCABRTheme() {
        //TelaHistorico(controleDeNavegacao)
    }
}