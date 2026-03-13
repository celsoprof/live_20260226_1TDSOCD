package br.com.fiap.imc_abr.repository

import android.content.Context
import br.com.fiap.imc_abr.dao.ImcDatabase
import br.com.fiap.imc_abr.model.Pesagem

class PesagemRepository(context: Context) {

    private val database = ImcDatabase.getDatabase(context).pesagemDao()

    fun gravar(pesagem: Pesagem): Long {
        return database.gravar(pesagem)
    }

    fun listar(): List<Pesagem> {
        return database.listar()
    }

}