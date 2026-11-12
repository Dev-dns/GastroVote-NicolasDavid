package com.example.gastrovotedavidns.model

import androidx.annotation.StringRes
import com.example.gastrovotedavidns.R

//Cogemos el Id con StringRes porque aquí al no tener ni contexto ni ser composable no podemos acceder de manera directa
enum class TamanioTapa(@StringRes val nombreRes: Int, val multiplicador: Int) {
    TAPA(R.string.tapa_mayus, 1),
    MEDIA(R.string.media_raci_n, 2),
    RACION(R.string.raci_n_mayus, 3)
}