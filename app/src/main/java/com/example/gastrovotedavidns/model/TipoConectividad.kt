package com.example.gastrovotedavidns.model

import androidx.annotation.StringRes
import com.example.gastrovotedavidns.R

enum class TipoConectividad (@StringRes val textoRes: Int){
    WIFI((R.string.conexion_wifi)),
    DATOS((R.string.conexion_datos)),
    SIN_CONEXIÓN((R.string.conexion_sin_conexion))
}