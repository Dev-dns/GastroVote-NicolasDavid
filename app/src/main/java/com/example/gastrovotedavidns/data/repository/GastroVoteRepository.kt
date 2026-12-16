package com.example.gastrovotedavidns.data.repository

import android.content.Context
import androidx.compose.runtime.remember
import com.example.gastrovotedavidns.LOGRO_CORAZON_TAPERO
import com.example.gastrovotedavidns.LOGRO_CRITICO_GASTRONOMICO
import com.example.gastrovotedavidns.LOGRO_PRIMER_BOCADO
import com.example.gastrovotedavidns.LOGRO_RUTA_COMPLETADA
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.database.GastroVoteDatabase
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.data.database.entidades.BarConResenas
import com.example.gastrovotedavidns.data.database.entidades.Logro
import com.example.gastrovotedavidns.data.database.entidades.Resenia
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import org.json.JSONArray
import kotlin.collections.mutableListOf

class GastroVoteRepository(context : Context){

    private val dao = GastroVoteDatabase.getInstance(context).gastroVoteDAO()

    val bares : Flow<List<Bar>> = dao.obtenerBares()


    //Metodos del DAO expuestos para su uso

    val favoritos : Flow<List<Bar>> = dao.obtenerFavoritos()


    suspend fun totalBaresReseniados(): Int = dao.totalBaresReseniadosDistintos()

    suspend fun totalBaresRuta(): Int = dao.contarBaresCarga()

    val baresConResenias : Flow<List<BarConResenas>> = dao.obtenerBaresConResenias()

    fun obtenerReseniasBar(barId: Int): Flow<List<Resenia>> = dao.obtenerReseniasBar(barId)

    fun obtenerBarConResenia(barId: Int) : Flow<BarConResenas?> = dao.obtenerBarConResenia(barId)

    val totalBares : Flow<Int> = dao.totalBares()


    suspend fun insertarResenia(resenia: Resenia): List<Int> {
        dao.insertarResena(resenia)
        return comprobarLogros()
    }

    suspend fun modificarResenia(resenia: Resenia) {
        dao.modificarResena(resenia)
    }

    suspend fun borrarResenia(resenia: Resenia) : List<Int> {
        dao.borrarResena(resenia)
        return comprobarLogros()
    }

    suspend fun actualizarFavorito(bar : Bar) :List<Int>{
        dao.actualizarFavorito(bar)
        return comprobarLogros()
    }

    fun obtenerPuntuacionMedia(barId: Int) : Flow<Double?> = dao.obtenerPuntuacionMedia(barId)


    val baresDistintosReseniados:  Flow<Int> = dao.contarBaresDistintosReseniados()

    val misResenias :Flow<List<Resenia>> = dao.obtenerMisResenias()

    suspend fun obtenerReseniaId(Reseniaid : Int) : Resenia? {
        val resenia = dao.obtenerReseniaId(Reseniaid)
        return resenia
    }

    val logros : Flow<List<Logro>> = dao.obtenerLogros()



    suspend fun baresRestantes() : Int{
        return dao.contarBaresCarga() - dao.totalBaresReseniadosDistintos()
    }



    //Metodo proporcionado por la profesora
    private suspend fun leerBaresJson(context: Context): List<Bar> {
        return withContext(Dispatchers.IO) {
            val texto = context.assets.open("bares.json").bufferedReader().use { it.readText() }
            val array = JSONArray(texto)
             (0 until array.length()).map { i ->
                val o = array.getJSONObject(i)
                Bar(
                    o.getInt("id"), o.getString("nombre"), o.getString("tapa"),
                    o.getString("descripcion"), o.getDouble("precio"), o.getString("direccion"),
                    o.getString("telefono"), o.getString("web"), favorito = false
                )
            }
        }
    }

    //Metodo de carga de datos
    suspend fun cargarDatosIniciales(context : Context){
        if(dao.contarBaresCarga() == 0){
            dao.insertarListaBares(leerBaresJson(context))
        }
        if(dao.contarLogrosCarga() == 0){
            val logros = listOf(
                Logro(LOGRO_PRIMER_BOCADO, nombre = context.getString(R.string.logro_primer_bocado_nombre), descripcion = context.getString(R.string.logro_primer_bocado_descripcion), conseguido = false, fecha = null),
                Logro(LOGRO_CORAZON_TAPERO, nombre = context.getString(R.string.logro_corazon_tapero_nombre), descripcion = context.getString(R.string.logro_corazon_tapero_descripcion), conseguido = false, fecha = null),
                Logro(LOGRO_RUTA_COMPLETADA, nombre = context.getString(R.string.logro_ruta_completada_nombre), descripcion = context.getString(R.string.logro_ruta_completada_descripcion), conseguido = false,fecha = null),
                Logro(LOGRO_CRITICO_GASTRONOMICO, nombre = context.getString(R.string.logro_critico_gastronomico_nombre), descripcion = context.getString(R.string.logro_critico_gastronomico_descripcion), conseguido = false, fecha = null)
            )
            dao.insertarListaLogros(logros)
        }
    }



    private suspend fun comprobarLogros(): List<Int>{
        val totalBaresReseniados = dao.totalBaresReseniadosDistintos()

        val resultados = mutableListOf<Int>()


        //Primer bocado
        if(dao.totalResenias() >= 1){
            if(dao.marcarLogroConseguido(LOGRO_PRIMER_BOCADO, fecha = System.currentTimeMillis()) == 1){
                resultados.add(LOGRO_PRIMER_BOCADO)
            }
        }
        //Critico Gastronomico
        if(totalBaresReseniados >= 3){
            if(dao.marcarLogroConseguido(LOGRO_CRITICO_GASTRONOMICO, fecha = System.currentTimeMillis()) == 1){
                resultados.add(LOGRO_CRITICO_GASTRONOMICO)
            }
        }
        //Corazon Tapero
        if(dao.numeroFavoritos() >=3){
            if(dao.marcarLogroConseguido(LOGRO_CORAZON_TAPERO, fecha = System.currentTimeMillis()) == 1){
                resultados.add(LOGRO_CORAZON_TAPERO)
            }
        }
        //Ruta completada
        if(totalBaresReseniados == dao.contarBaresCarga()){
            if(dao.marcarLogroConseguido(LOGRO_RUTA_COMPLETADA, fecha = System.currentTimeMillis()) == 1){
                resultados.add(LOGRO_RUTA_COMPLETADA)
            }
        }

        return resultados
    }


}