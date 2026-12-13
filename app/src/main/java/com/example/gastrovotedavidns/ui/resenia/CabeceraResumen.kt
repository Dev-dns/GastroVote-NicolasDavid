package com.example.gastrovotedavidns.ui.resenia

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.R

@Composable
fun Cabecera() {
    //Imagen del banner de Gastrovote
    Image(
        painter = painterResource(R.drawable.banner_gastrovote_resenia),
        contentDescription = stringResource(R.string.descripcion_banner),
        modifier = Modifier.fillMaxWidth(),
        contentScale = ContentScale.FillWidth
    )
    //Subtitulo
    Text(
        text = stringResource(R.string.ruta_de_la_tapa),
        color = MaterialTheme.colorScheme.secondary,
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(12.dp)
    )
}

@Composable
fun Resumen(resumen: String) {
    Row(horizontalArrangement = Arrangement.Center) {
        Text(
            resumen, modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.secondary)
                .padding(12.dp)
                ,
        )
    }
}

@Composable
fun BarraProgreso(reseniados: Int, numeroTotalBares: Int) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(10.dp)) {
        Text(
            stringResource(R.string.progreso_ruta, reseniados, numeroTotalBares),
            modifier = Modifier.padding(10.dp)
        )
        LinearProgressIndicator(
            progress = { if (numeroTotalBares == 0) 0f else reseniados.toFloat() / numeroTotalBares },
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.secondary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )
    }
}



