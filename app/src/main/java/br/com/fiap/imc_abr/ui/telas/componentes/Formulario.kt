package br.com.fiap.imc_abr.ui.telas.componentes

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.fiap.imc_abr.ui.theme.IMCABRTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import br.com.fiap.imc_abr.calculadora.calcularIMC
import br.com.fiap.imc_abr.calculadora.classificarImc
import br.com.fiap.imc_abr.model.Pesagem
import br.com.fiap.imc_abr.repository.PesagemRepository
import java.time.LocalDate

@Composable
fun Formulario(aoCalcular: (Double) -> Unit) {

    val contexto = LocalContext.current
    val dados = contexto.getSharedPreferences("registro_peso_altura", Context.MODE_PRIVATE)

    val pesoGravado = dados.getString("peso", "")
    val alturaGravada = dados.getString("altura", "")


    var pesoNovo by remember {
        mutableStateOf(pesoGravado ?: "") // Elvis operator
    }

    var alturaNova by remember { // delegate
        mutableStateOf(alturaGravada ?: "")
    }

    var pesagemRepository = PesagemRepository(contexto)

    Column (
        modifier = Modifier
            .padding(
                vertical = 16.dp,
                horizontal = 32.dp
            )
            .fillMaxWidth()
    ){
        OutlinedTextField(
            value = pesoNovo,
            onValueChange = { novoValor ->
                pesoNovo = novoValor
            },
            modifier = Modifier
                .fillMaxWidth(),
            label = {
                Text(
                    text = "Digite o seu peso em Kg"
                )
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = alturaNova,
            onValueChange = {
                alturaNova = it
            },
            modifier = Modifier
                .fillMaxWidth(),
            label = {
                Text(
                    text = "Digite a sua altura em metros"
                )
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            )
        )
        Row(
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth()
                .height(48.dp)
                .background(Color.Transparent),
            horizontalArrangement = Arrangement.SpaceBetween) {
            Button(
                onClick = {},
                modifier = Modifier
                    .padding(end = 2.dp)
                    .weight(1f),
                shape = RoundedCornerShape(
                    8.dp
                ),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF9800),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "LIMPAR"
                )
            }
            Button(
                onClick = {
                    val editor = dados.edit()
                    editor.putString("peso", pesoNovo)
                    editor.putString("altura", alturaNova)
                    editor.apply()

                    val imc = calcularIMC(pesoNovo.toDouble(), alturaNova.toDouble())
                    val classificacao = classificarImc(imc)

                    val pesagem = Pesagem(
                        peso = pesoNovo.toDouble(),
                        altura = alturaNova.toDouble(),
                        dataPesagem = LocalDate.now().toString(),
                        imc = imc,
                        classificacao = classificacao
                    )

                    val id = pesagemRepository.gravar(pesagem)
                    println("O id criado foi: $id")

                    aoCalcular(imc)
                },
                modifier = Modifier
                    .padding(start = 2.dp)
                    .weight(1f),
                shape = RoundedCornerShape(
                    8.dp
                ),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF009688),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "CALCULAR"
                )
            }
        }
    }
}

@Preview
@Composable
private fun FormularioPreview() {
    IMCABRTheme() {
        Formulario(aoCalcular = {})
    }
}