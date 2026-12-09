package com.example.gastrovotedavidns.data.database.entidades

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Bar(
    @PrimaryKey val id : Int,
    val nombre: String,
    val tapa : String,
    val descripcionTapa: String,
    val precioTapa: Double,
    val direccionBar : String,
    val telefonoBar : String,
    val webBar : String,
    val favorito : Boolean

)