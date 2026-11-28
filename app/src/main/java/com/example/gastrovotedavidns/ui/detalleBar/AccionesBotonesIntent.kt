package com.example.gastrovotedavidns.ui.detalleBar

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.model.Bar
import androidx.core.net.toUri

//Necesitamos una función que compruebe si existen aplicaciones para atender el intent que se lanza, si no lo hay, lanzamos un toast avisando al usuario
private fun comprobarAppLanzar(context : Context, intent : Intent, lanzar : Intent = intent ){
    if (intent.resolveActivity(context.packageManager) != null){
        context.startActivity(lanzar)
    }else{
        Toast.makeText(context,
            context.getString(R.string.no_se_encuentra_una_app_para_lanzar_la_acci_n), Toast.LENGTH_SHORT).show()
    }
}

fun accionBotonLlamar(context : Context, telefono : String){
    //Le quitamos los espacios al telefono para que no haya errores
    val numero = telefono.replace(" ", "")
    val intent = Intent(Intent.ACTION_DIAL, "tel:$numero".toUri())
    comprobarAppLanzar(context, intent)
}

fun accionBotonAbrirWeb(context : Context, web : String){
    val intent = Intent(Intent.ACTION_VIEW, web.toUri())
    comprobarAppLanzar(context,intent)
}

fun accionBotonComoLlegar(context : Context, direccion : String){
    val intent = Intent(Intent.ACTION_VIEW, ("geo:0,0?q=" + Uri.encode(direccion)).toUri())
    comprobarAppLanzar(context,intent)
}

fun accionBotonCompartir(context: Context, bar: Bar){
    //Creamos el texto para compartir
    val texto = context.getString(R.string.texto_compartir, bar.tapa, bar.nombre)

    val intent  = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain" // Indicamos que lo que va a enviar es un texto plano
        putExtra(Intent.EXTRA_TEXT,texto)
    }
    
    //Necesitamos comprobar el intent y lanzamos el selector de apps para que el usuario elija la que quiera
    val selector = Intent.createChooser(intent, context.getString(R.string.compartir_con))
    comprobarAppLanzar(context, intent,selector)
}