package com.example.gastrovotedavidns.red

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.example.gastrovotedavidns.model.TipoConectividad

fun conexionDispositivo(context : Context): TipoConectividad{
    val connectivityManager = context.getSystemService(ConnectivityManager::class.java) ?: return TipoConectividad.SIN_CONEXIÓN

    val red = connectivityManager.activeNetwork ?: return TipoConectividad.SIN_CONEXIÓN

    val capacidades = connectivityManager.getNetworkCapabilities(red) ?: return TipoConectividad.SIN_CONEXIÓN

    return if(capacidades.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)){
        TipoConectividad.WIFI
    }else if(capacidades.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)){
        TipoConectividad.DATOS
    }else {
        TipoConectividad.SIN_CONEXIÓN
    }

}
