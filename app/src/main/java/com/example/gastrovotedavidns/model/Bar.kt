package com.example.gastrovotedavidns.model

fun crearListaBares(listaBares: Array<String>,listaTapas: Array<String>,descripcionesTapas: Array<String>,preciosTapas: Array<String>,estrellasTapa : Array<String>) : List<Bar>{
    val totalBares = listaBares.size
    if(listaTapas.size != totalBares || descripcionesTapas.size != totalBares || preciosTapas.size != totalBares || estrellasTapa.size != totalBares){
        throw IllegalArgumentException("Alguna de las listas recibidas no cumple con el tamaño necesario")
    }


        return List(listaBares.size) { i ->
            Bar(
                nombre = listaBares[i],
                tapa = listaTapas[i],
                descripcionTapa = descripcionesTapas[i],
                precioTapa = preciosTapas[i].toDoubleOrNull() ?: 0.0,
                estrellasTapa = estrellasTapa[i].toIntOrNull() ?: 0
            )
        }

}

data class Bar(
    val nombre: String,
    val tapa : String ,
    val descripcionTapa: String,
    val precioTapa: Double,
    val estrellasTapa : Int,
)