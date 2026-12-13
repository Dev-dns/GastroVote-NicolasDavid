package com.example.gastrovotedavidns.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.database.entidades.Resenia
import com.example.gastrovotedavidns.model.TamanioTapa
import java.text.DateFormat
import java.util.Date

@Composable
fun TarjetaResenia(
    resenia: Resenia,
    modifier: Modifier = Modifier,
    nombreBar: String? = null
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.secondary)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            if (nombreBar != null) {
                Text(
                    text = nombreBar,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = formatearFecha(resenia.fecha),
                    style = MaterialTheme.typography.labelLarge
                )
                PuntuacionMedia(resenia.puntuacion.toDouble())
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = nombreTamanio(resenia.tamanio),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = stringResource(R.string.formato_precio, resenia.precioFinal),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = stringResource(R.string.tarjeta_calidad_precio, resenia.calidadPrecio),
                    style = MaterialTheme.typography.bodySmall
                )
                if (resenia.meGusta) {
                    Icon(
                        painter = painterResource(R.drawable.heart),
                        contentDescription = stringResource(R.string.me_gusta),
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            if (resenia.etiquetas.isNotBlank()) {
                Text(
                    text = resenia.etiquetas,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            if (resenia.comentario.isNotBlank()) {
                Text(
                    text = resenia.comentario,
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = FontStyle.Italic
                )
            }
        }
    }
}

@Composable
private fun nombreTamanio(tamanio: String): String {
    val tamanioTapa = TamanioTapa.entries.firstOrNull { it.name == tamanio }
    return if (tamanioTapa != null) stringResource(tamanioTapa.nombreRes) else tamanio
}

private fun formatearFecha(fecha: Long): String =
    DateFormat.getDateInstance(DateFormat.MEDIUM).format(Date(fecha))
