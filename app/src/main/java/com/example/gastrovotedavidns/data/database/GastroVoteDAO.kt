package com.example.gastrovotedavidns.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.data.database.entidades.BarConResenas
import com.example.gastrovotedavidns.data.database.entidades.Resenia
import kotlinx.coroutines.flow.Flow

@Dao
interface GastroVoteDAO{ // Como las tablas son pocas, prefiero aplicar todas las consultas en un mismo DAO asi como un unico Repositorio

    @Query("SELECT * from bar")
    fun obtenerBares(): Flow<List<Bar>>

    @Query("select * from bar where favorito = 1")
    fun obtenerFavoritos() : Flow<List<Bar>>

    @Transaction
    @Query("select * from bar where id = :barid")
    fun obtenerBarConResenia(barid : Int) : Flow<BarConResenas>

    @Update
    suspend fun marcarFavorito(bar : Bar)

    @Update
    suspend fun desmarcarFavorito(bar : Bar)

    @Insert
    suspend fun insertarResena(resenia : Resenia)

    @Update
    suspend fun modificarResena(resenia : Resenia)

    @Delete
    suspend fun borrarResena(resenia : Resenia)

    @Query("select avg(resenia.puntuacion) from resenia where resenia.barId = :barId")
    fun obtenerPuntuacionMedia(barId : Int) : Flow<Double?>

    @Query("select count(distinct resenia.barId) from resenia")
    fun contarBaresDistintosReseniados() : Flow<Int>

    @Query("select * from resenia order by resenia.fecha desc")
    fun obtenerMisResenias() : Flow<List<Resenia>>


}