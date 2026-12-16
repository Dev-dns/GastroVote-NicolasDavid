package com.example.gastrovotedavidns.model

import com.example.gastrovotedavidns.LOGRO_CORAZON_TAPERO
import com.example.gastrovotedavidns.LOGRO_CRITICO_GASTRONOMICO
import com.example.gastrovotedavidns.LOGRO_PRIMER_BOCADO
import com.example.gastrovotedavidns.LOGRO_RUTA_COMPLETADA
import com.example.gastrovotedavidns.R

fun obtenerTextoLogros(idLogro : Int): Pair<Int, Int> = when (idLogro){
    LOGRO_PRIMER_BOCADO -> Pair(R.string.logro_primer_bocado_nombre,R.string.logro_primer_bocado_descripcion)
    LOGRO_CRITICO_GASTRONOMICO -> Pair(R.string.logro_critico_gastronomico_nombre,R.string.logro_critico_gastronomico_descripcion)
    LOGRO_CORAZON_TAPERO -> Pair(R.string.logro_corazon_tapero_nombre,R.string.logro_corazon_tapero_descripcion)
    LOGRO_RUTA_COMPLETADA -> Pair(R.string.logro_ruta_completada_nombre,R.string.logro_ruta_completada_descripcion)
    else -> Pair(R.string.error, R.string.logro_desconocido)
}
