package com.example.gastrovotedavidns.data.database.entidades

import androidx.room.Entity

fun crearListaBares(listaBares: Array<String>,listaTapas: Array<String>,descripcionesTapas: Array<String>,preciosTapas: Array<String>,estrellasTapa : Array<String>,direccionBares : Array<String>,telefonosBares : Array<String>,webBares : String) : List<Bar>{
    val totalBares = listaBares.size
    if(telefonosBares.size != totalBares || direccionBares .size != totalBares ||listaTapas.size != totalBares || descripcionesTapas.size != totalBares || preciosTapas.size != totalBares || estrellasTapa.size != totalBares){
        throw IllegalArgumentException("Alguna de las listas recibidas no cumple con el tamaño necesario")
    }

        return List(listaBares.size) { i ->
            Bar(
                id = -1, // PREVENTIVO HASTA OBTENERLO POR DB
                nombre = listaBares[i],
                tapa = listaTapas[i],
                descripcionTapa = descripcionesTapas[i],
                precioTapa = preciosTapas[i].toDoubleOrNull() ?: 0.0,
                estrellasTapa = estrellasTapa[i].toIntOrNull() ?: 0,
                direccionBar = direccionBares[i],
                telefonoBar = telefonosBares[i],
                webBar = webBares,
                favorito = false // PREVENTIVO HASTA OBTENERLO POR DB
            )
        }

}

@Entity
data class Bar(
    val id : Int,
    val nombre: String,
    val tapa : String ,
    val descripcionTapa: String,
    val precioTapa: Double,
    val estrellasTapa : Int,
    val direccionBar : String,
    val telefonoBar : String,
    val webBar : String,
    val favorito : Boolean

)