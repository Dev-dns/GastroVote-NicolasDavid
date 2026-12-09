package com.example.gastrovotedavidns.data.database.entidades

import androidx.room.PrimaryKey

data class Logro(
    @PrimaryKey val id : Int,
    val nombre : String,
    val descripcion : String,
    val conseguido : Boolean,
    val fecha : Long
)