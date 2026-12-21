package com.example.gastrovotedavidns.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.database.entidades.Logro
import com.example.gastrovotedavidns.model.obtenerTextoLogros

@Composable
fun TarjetaLogro(logro: Logro, modifier: Modifier = Modifier) {
    val (nombreRes, descripcionRes) = obtenerTextoLogros(logro.id)

    val colores = if (logro.conseguido) {
        CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
    } else {
        CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
    val borde = if (logro.conseguido) MaterialTheme.colorScheme.secondary
                else MaterialTheme.colorScheme.outline

    Card(
        modifier = modifier
            .fillMaxWidth()
            .alpha(if (logro.conseguido) 1f else 0.6f),
        shape = RoundedCornerShape(16.dp),
        colors = colores,
        border = BorderStroke(2.dp, borde)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                painter = painterResource(if (logro.conseguido) R.drawable.star else R.drawable.star_outline),
                contentDescription = stringResource(
                    if (logro.conseguido) R.string.descripcion_logro_conseguido
                    else R.string.descripcion_logro_pendiente
                ),
                tint = if (logro.conseguido) MaterialTheme.colorScheme.secondary
                       else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(36.dp)
            )
            Text(
                text = stringResource(nombreRes),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = stringResource(descripcionRes),
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center
            )
            Text(
                text = if (logro.conseguido && logro.fecha != null) {
                    stringResource(R.string.logro_conseguido_el, formatearFecha(logro.fecha))
                } else {
                    stringResource(R.string.logro_pendiente)
                },
                style = MaterialTheme.typography.labelMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}
