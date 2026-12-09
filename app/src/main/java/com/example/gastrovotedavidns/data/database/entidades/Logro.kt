package com.example.gastrovotedavidns.data.database.entidades

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Logro(
    @PrimaryKey val id : Int,
    val nombre : String,
    val descripcion : String,
    val conseguido : Boolean,
    val fecha : Long
)