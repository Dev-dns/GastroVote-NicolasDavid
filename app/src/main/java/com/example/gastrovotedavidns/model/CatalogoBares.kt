package com.example.gastrovotedavidns.model

import android.content.Context
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.data.database.entidades.crearListaBares

//Utilizamos una nueva Clase para crear el catalogo de los bares, sera utilizada en pantallas como Ruta, donde la llamaremos para obtener la lista de bares, en el Main quitaremos el crearListaBares por esta nueva, unicamente recibe el contexto
fun cargarCatalogo(context: Context): List<Bar> {
    val r = context.resources
    return crearListaBares(
        r.getStringArray(R.array.lista_bares),
        r.getStringArray(R.array.lista_tapas),
        r.getStringArray(R.array.descripciones_tapas),
        r.getStringArray(R.array.precios_tapas),
        r.getStringArray(R.array.puntuaciones_tapas),
        r.getStringArray(R.array.direcciones_bares),
        r.getStringArray(R.array.telefonos_bares),
        r.getString(R.string.web_bares)

    )
}

fun totalBares(context: Context): Int =
    context.resources.getStringArray(R.array.lista_bares).size