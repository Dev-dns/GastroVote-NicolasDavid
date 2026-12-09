package com.example.gastrovotedavidns.data.database.entidades

import androidx.room.Embedded
import androidx.room.Relation

data class BarConResenas(
    @Embedded val bar : Bar,
    @Relation(parentColumn = "id", entityColumn = "barId")
    val resenia : List<Resenia>
)
