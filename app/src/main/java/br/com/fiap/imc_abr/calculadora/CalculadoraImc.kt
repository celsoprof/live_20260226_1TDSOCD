package br.com.fiap.imc_abr.calculadora

import kotlin.math.pow

fun calcularIMC(peso: Double, altura: Double): Double {
    return peso / altura.pow(2)
}

fun classificarImc(imc: Double): String {

    when(imc){
        in 0.0..18.5 -> return "Abaixo do peso"
        in 18.6..24.9 -> return "Peso normal"
        else -> return "Acima do peso"
    }

}

