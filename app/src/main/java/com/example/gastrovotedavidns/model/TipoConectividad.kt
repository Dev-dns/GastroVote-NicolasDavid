package com.example.gastrovotedavidns.model

import androidx.annotation.StringRes
import com.example.gastrovotedavidns.R

enum class TipoConectividad (@StringRes val textoRes: Int){
    WIFI((R.string.conectado_por_wifi)),
    DATOS((R.string.conectado_por_datos_m_viles)),
    SIN_CONEXIÓN((R.string.el_dispositivo_no_se_encuentra_conectado))
}