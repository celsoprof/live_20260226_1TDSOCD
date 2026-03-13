package br.com.fiap.imc_abr.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import br.com.fiap.imc_abr.model.Pesagem

@Dao
interface PesagemDao {

    @Insert
    fun gravar(pesagem: Pesagem): Long

    @Query("SELECT * FROM pesagens ORDER BY id DESC")
    fun listar(): List<Pesagem>

    @Update
    fun atualizar(pesagem: Pesagem)

    @Delete
    fun excluir(pesagem: Pesagem)

}