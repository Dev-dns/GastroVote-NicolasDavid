package com.example.gastrovotedavidns.ui.components

import java.text.DateFormat
import java.util.Date

fun formatearFecha(fecha: Long): String =
    DateFormat.getDateInstance(DateFormat.MEDIUM).format(Date(fecha))
