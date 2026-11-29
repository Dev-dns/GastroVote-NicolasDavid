package com.example.gastrovotedavidns.ui.components

import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.example.gastrovotedavidns.R

//Necesitamos una función que compruebe si existen aplicaciones para atender el intent que se lanza, si no lo hay, lanzamos un toast avisando al usuario
fun comprobarAppLanzar(context : Context, intent : Intent, lanzar : Intent = intent ){
    if (intent.resolveActivity(context.packageManager) != null){
        context.startActivity(lanzar)
    }else{
        Toast.makeText(context,
            context.getString(R.string.no_se_encuentra_una_app_para_lanzar_la_acci_n), Toast.LENGTH_SHORT).show()
    }
}

fun compartirGastroVote(context: Context) {
    val texto =
        context.getString(R.string.estoy_haciendo_la_ruta_de_la_tapa_de_murcia_con_gastrovote_de_david_nicol_s_ap_ntate)
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, texto)
    }
    val selector = Intent.createChooser(intent, context.getString(R.string.compartir_con))
    comprobarAppLanzar(context, intent, selector)
}