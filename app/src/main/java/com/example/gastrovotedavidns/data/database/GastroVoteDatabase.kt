package com.example.gastrovotedavidns.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.data.database.entidades.BarConResenas
import com.example.gastrovotedavidns.data.database.entidades.Logro
import com.example.gastrovotedavidns.data.database.entidades.Resenia

@Database(entities = [Bar::class, Resenia::class, Logro::class], version = 1)
abstract class GastroVoteDatabase : RoomDatabase(){

    abstract fun gastroVoteDAO() : GastroVoteDAO // Implementamos el DAO

    companion object{
        @Volatile // Con esto todos los hilos acceden al mismo valor

        private var instancia : GastroVoteDatabase? = null // Inicializamos la instancia

        fun getInstance(context: Context) : GastroVoteDatabase =
            instancia ?: synchronized(this){ // Si no existe, procedemos a crearla
                instancia ?: Room.databaseBuilder(
                                context.applicationContext,
                    GastroVoteDatabase::class.java,
                    "gastrovote.db" // Ese es el nombre del fichero de la db
                            ).fallbackToDestructiveMigration(false).build().also { instancia = it }
            }



    }

}