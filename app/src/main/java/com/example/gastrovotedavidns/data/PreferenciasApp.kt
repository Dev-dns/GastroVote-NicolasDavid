package com.example.gastrovotedavidns.data

import android.content.Context
import androidx.core.content.edit
import com.example.gastrovotedavidns.NOMBRE_PREFERENCIAS
import com.example.gastrovotedavidns.PREF_BIENVENIDA_VISTA
import com.example.gastrovotedavidns.PREF_NOMBRE
import com.example.gastrovotedavidns.PREF_NOTIFICACIONES

//Utilizo esta clase centralizada para tratar con las preferencias, asi no tengo las cosas repartidas por la app, generando asi incoherencias
class PreferenciasApp(context: Context) {

    private val prefs = context.getSharedPreferences(NOMBRE_PREFERENCIAS, Context.MODE_PRIVATE)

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