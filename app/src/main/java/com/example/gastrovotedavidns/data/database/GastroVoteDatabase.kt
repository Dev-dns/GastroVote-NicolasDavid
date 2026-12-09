package com.example.gastrovotedavidns.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.data.database.entidades.BarConResenias
import com.example.gastrovotedavidns.data.database.entidades.Logro
import com.example.gastrovotedavidns.data.database.entidades.Resenia

@Database(entities = [Bar::class, Resenia::class, Logro::class, BarConResenias::class], version = 1)
abstract class AppDatabase : RoomDatabase(){

    abstract fun GastroVoteDAO() : GastroVoteDAO // Implementamos el DAO

    companion object{
        @Volatile // Con esto todos los hilos acceden al mismo valor

        private var instancia : AppDatabase? = null // Inicializamos la instancia

        fun getInstance(context: Context) : AppDatabase =
            instancia ?: synchronized(this){ // Si no existe, procedemos a crearla
                instancia ?: Room.databaseBuilder(
                    context.applicationContext, AppDatabase::class.java,"dbAppRoom" // Ese es el nombre del fichero
                ).build().also { instancia = it }
            }



    }

}