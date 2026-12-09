package com.example.gastrovotedavidns.ui.resenia

import android.content.Context
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.logic.calcularPrecio
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.model.TamanioTapa

//Sacamos la lógica que teníamos dentro del botón de publicar reseña aquí, para tenerlo modularizado, usamos la misma lógica, pero la sacamos para poder llamarla desde cualquier parte, tiene que recibir todas las variables con la que trabajará
fun construirResumen(
    context: Context, bar: Bar, tamanio: TamanioTapa,
    estrellas: Int, textoEstrellas: String, calidadPrecio: Float, meGusta: Boolean,
    vegetariana: Boolean, sinGluten: Boolean, picante: Boolean,
    descuento: Boolean, comentario: String
): String {
    val cantidad = tamanio.multiplicador
    val precio = bar.precioTapa
    val subtotal = precio * cantidad
    val precioFinal = calcularPrecio(precio, cantidad, descuento)

    val gusta = context.getString(if (meGusta) R.string.si else R.string.no)
    val etiquetas = listOfNotNull(
        if (vegetariana) context.getString(R.string.vegetariana) else null,
        if (sinGluten) context.getString(R.string.sin_gluten) else null,
        if (picante) context.getString(R.string.picante) else null
    ).joinToString(", ").ifEmpty { context.getString(R.string.resumen_sin_etiquetas) }

    var texto = ""
    texto += context.getString(R.string.resumen_linea_tapa_bar, bar.tapa, bar.nombre)
    texto += context.getString(R.string.resumen_linea_tamanio, context.getString(tamanio.nombreRes), estrellas, textoEstrellas)
    texto += context.getString(R.string.resumen_linea_calidad_gusta, calidadPrecio, gusta)
    texto += context.getString(R.string.resumen_linea_etiquetas, etiquetas)
    texto += context.getString(R.string.resumen_linea_comentario, comentario.ifBlank { context.getString(R.string.resumen_sin_comentario)})
    texto += context.getString(R.string.resumen_linea_precio, precio, cantidad, subtotal)
    texto += if (descuento) context.getString(R.string.resumen_linea_descuento, subtotal - precioFinal)
    else context.getString(R.string.resumen_linea_sin_descuento)
    texto += context.getString(R.string.resumen_linea_precio_final, precioFinal)
    return texto
}
