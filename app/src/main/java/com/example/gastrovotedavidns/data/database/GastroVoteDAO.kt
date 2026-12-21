package com.example.gastrovotedavidns.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.data.database.entidades.BarConResenas
import com.example.gastrovotedavidns.data.database.entidades.Logro
import com.example.gastrovotedavidns.data.database.entidades.Resenia
import kotlinx.coroutines.flow.Flow

@Dao
interface GastroVoteDAO{ // Como las tablas son pocas, prefiero aplicar todas las consultas en un mismo DAO asi como un unico Repositorio

    @Query("SELECT * from bar")
    fun obtenerBares(): Flow<List<Bar>>

    @Transaction
    @Query("select * from bar where favorito = 1")
    fun obtenerFavoritos() : Flow<List<BarConResenas>>

    @Transaction
    @Query("select * from bar where id = :barId")
    fun obtenerBarConResenia(barId : Int) : Flow<BarConResenas?>

    @Query("select count(*) from bar")
    fun totalBares() : Flow<Int>

    @Transaction
    @Query("select * from bar")
    fun obtenerBaresConResenias() : Flow<List<BarConResenas>>

    //Utilizado nada más un metodo de actualizar, ya que le pasamos el bar y mira el valor de favorito cambiado
    @Update
    suspend fun actualizarFavorito(bar : Bar)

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


    @Query("select * from resenia where resenia.barId = :barId order by fecha desc")
    fun obtenerReseniasBar(barId : Int) : Flow<List<Resenia>>

    @Query("select * from resenia where id = :id")
    suspend fun obtenerReseniaId(id : Int) : Resenia?

    @Query("select count(*) from resenia")
    suspend fun totalResenias() : Int

    @Query("select count(*) from bar where bar.favorito = 1")
    suspend fun numeroFavoritos() : Int

    @Query("select count(distinct resenia.barId) from resenia")
    suspend fun totalBaresReseniadosDistintos() : Int

    @Query("SELECT * from logro")
    fun obtenerLogros(): Flow<List<Logro>>

    @Query("update logro set conseguido = 1 , fecha = :fecha where logro.id = :idLogro and conseguido !=1")
    suspend fun marcarLogroConseguido(idLogro : Int, fecha : Long =  System.currentTimeMillis()) : Int

    @Query("SELECT count(*) from bar")
    suspend fun contarBaresCarga(): Int

    @Query("SELECT count(*) from logro")
    suspend fun contarLogrosCarga(): Int

    @Insert
    suspend fun insertarListaBares(items : List<Bar>)

    @Insert
    suspend fun insertarListaLogros(items : List<Logro>)



}