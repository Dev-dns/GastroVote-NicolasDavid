package com.example.gastrovotedavidns.data.database.entidades

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity
data class Resenia (
    @PrimaryKey(autoGenerate = true) val id : Int,
    val nombre : String,
    val barId : Int,
    val fecha : Long,
    val tamanio : String,
    val precioFinal : Int,
    val puntuacion : Int,
    val calidadPrecio : Int,
    val etiquetas : String,
    val meGusta : Boolean,
    val comentario : String

)