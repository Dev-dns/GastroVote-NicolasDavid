package com.example.gastrovotedavidns.data.database.entidades

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    //Es necesario declarar las foreign key para que se puedan conectar bien
    foreignKeys = [ForeignKey(entity = Bar::class, parentColumns = ["id"], childColumns = ["barId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["barId"])]
)
data class Resenia (@PrimaryKey(autoGenerate = true) val id : Int = 0, // Asignamos valor por defecto a 0 para evitar errores
    val barId : Int,
    val fecha : Long,
    val tamanio : String,
    val precioFinal : Double,
    val puntuacion : Int,
    val calidadPrecio : Int,
    val etiquetas : String,
    val meGusta : Boolean,
    val comentario : String

)