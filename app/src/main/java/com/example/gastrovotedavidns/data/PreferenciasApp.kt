package com.example.gastrovotedavidns.data

import android.content.Context
import com.example.gastrovotedavidns.NOMBRE_PREFERENCIAS
import com.example.gastrovotedavidns.PREF_FAVORITO
import com.example.gastrovotedavidns.PREF_RESENIADO
import androidx.core.content.edit
import com.example.gastrovotedavidns.PREF_BIENVENIDA_VISTA
import com.example.gastrovotedavidns.PREF_LOGRO_MOSTRADO
import com.example.gastrovotedavidns.PREF_NOMBRE
import com.example.gastrovotedavidns.PREF_NOTIFICACIONES

//Utilizo esta clase centralizada para tratar con las preferencias, asi no tengo las cosas repartidas por la app, generando asi incoherencias
class PreferenciasApp(context: Context) {

    private val prefs = context.getSharedPreferences(NOMBRE_PREFERENCIAS, Context.MODE_PRIVATE)

    //Metodo para comprobar por las preferencias si un bar esta reseniado
    fun estaReseniado(posicion: Int): Boolean =
        prefs.getBoolean(PREF_RESENIADO + posicion, false) // Utilizo un nombre con _ para poder intercalar un numero que sera la posicion del bar

    fun marcarReseniado(posicion: Int) {
        prefs.edit { putBoolean(PREF_RESENIADO + posicion, true) }
    }

    //Calculamos el total de los bares reseniados para poder mostrarlo en la ruta, como ahora los bares reseniados esta en la sharedpreferences, habra que leerlo por aqui
    fun totalReseniados(totalBares: Int): Int {
        var total = 0
        for (posicion in 0 until totalBares) {
            if (estaReseniado(posicion)) total++
        }
        return total
    }

    fun esFavorito(posicion : Int) : Boolean =
        prefs.getBoolean(PREF_FAVORITO+posicion, false)


    fun cambiarFavorito(posicion: Int) : Boolean{
        //Cogemos el estado actual para poder cambiarlo
        val nuevoValor = !esFavorito(posicion)
        prefs.edit { putBoolean(PREF_FAVORITO + posicion, nuevoValor) }
        return nuevoValor
    }

    fun logroMostrado() : Boolean =
        prefs.getBoolean(PREF_LOGRO_MOSTRADO,false)


    fun marcarLogroMostrado(){
        prefs.edit { putBoolean(PREF_LOGRO_MOSTRADO, true) }
    }

    fun getNombre() : String =
        prefs.getString(PREF_NOMBRE, "" ) ?: ""

    fun guardarNombre(nombre : String){
        prefs.edit { putString(PREF_NOMBRE, nombre) }
    }

    fun notificacionesActivas() : Boolean =
        prefs.getBoolean(PREF_NOTIFICACIONES, false)

    fun guardarNotificaciones(activas: Boolean){
        prefs.edit { putBoolean(PREF_NOTIFICACIONES, activas) }
    }

    fun bienvenidaVista() : Boolean =
        prefs.getBoolean(PREF_BIENVENIDA_VISTA,false)

    fun marcarBienvenidaVista(){
        prefs.edit { putBoolean(PREF_BIENVENIDA_VISTA, true) }
    }



}