package br.com.fiap.imc_abr.dao

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import br.com.fiap.imc_abr.model.Pesagem

@Database(entities = [Pesagem::class], version = 1)
abstract class ImcDatabase: RoomDatabase() {

    abstract fun pesagemDao(): PesagemDao

    //Singleton
    companion object{

        private lateinit var instance: ImcDatabase

        fun getDatabase(context: Context): ImcDatabase{

            if(!::instance.isInitialized){
                instance = Room
                    .databaseBuilder(
                        context,
                        ImcDatabase::class.java,
                        "db_imc"
                    )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration(true)
                    .build()
            }

            return instance

        }


    }

}