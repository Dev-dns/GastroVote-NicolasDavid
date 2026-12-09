package com.example.gastrovotedavidns.ui.detalleBar

import android.content.Context
import android.content.Intent
import android.net.Uri
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.database.entidades.Bar
import androidx.core.net.toUri
import com.example.gastrovotedavidns.ui.components.comprobarAppLanzar

fun accionBotonLlamar(context : Context, telefono : String){
    //Le quitamos los espacios al telefono para que no haya errores
    val numero = telefono.replace(" ", "")
    val intent = Intent(Intent.ACTION_DIAL, "tel:$numero".toUri())
    comprobarAppLanzar(context, intent)
}

fun accionBotonAbrirWeb(context : Context, web : String){
    val intent = Intent(Intent.ACTION_VIEW, web.toUri())
    comprobarAppLanzar(context, intent)
}

fun accionBotonComoLlegar(context : Context, direccion : String){
    val intent = Intent(Intent.ACTION_VIEW, ("geo:0,0?q=" + Uri.encode(direccion)).toUri())
    comprobarAppLanzar(context, intent)
}

fun accionBotonCompartir(context: Context, bar: Bar){
    //Creamos el texto para compartir
    val texto = context.getString(R.string.texto_compartir_tapa, bar.tapa, bar.nombre)

    val intent  = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain" // Indicamos que lo que va a enviar es un texto plano
        putExtra(Intent.EXTRA_TEXT,texto)
    }
    
    //Necesitamos comprobar el intent y lanzamos el selector de apps para que el usuario elija la que quiera
    val selector = Intent.createChooser(intent, context.getString(R.string.titulo_selector_compartir))
    comprobarAppLanzar(context, intent, selector)
}