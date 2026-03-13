package br.com.fiap.imc_abr.ui.telas

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import br.com.fiap.imc_abr.ui.theme.IMCABRTheme

@Composable
fun HomeScreen(
    controleDeNavegacao: NavHostController = NavHostController(LocalContext.current)
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ){
        Column(
            modifier = Modifier
                .align(Alignment.Center)
        ) {
            Text(
                text = "IMC",
                fontSize = 100.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF9C27B0)
            )
            Text(
                text = "Tenha uma vida saudável!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xFF9C27B0)
            )
        }
        Button(
            onClick = {
                controleDeNavegacao.navigate("telaHistorico")
            },
            modifier = Modifier
                .padding(bottom = 32.dp)
                .align(Alignment.BottomCenter)
        ) {
            Text(
                text = "Começar"
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun HomeScreenPreview() {
    IMCABRTheme() {
        HomeScreen()
    }
}