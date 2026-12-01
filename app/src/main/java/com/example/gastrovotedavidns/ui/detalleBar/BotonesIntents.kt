package com.example.gastrovotedavidns.ui.detalleBar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.model.TipoConectividad
import com.example.gastrovotedavidns.ui.components.BotonSecundario

@Composable
fun BotonesIntents(
    onLlamar: () -> Unit,
    onWeb : () -> Unit,
    onComoLlegar: () -> Unit,
    onCompartir: () -> Unit,
    conexion: TipoConectividad
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            BotonSecundario(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                texto = stringResource(R.string.boton_llamar),
                onClick = {
                    onLlamar()
                }
            )
            BotonSecundario(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                texto = stringResource(R.string.boton_web),
                onClick = {
                    onWeb()
                },
                enabled = (conexion != TipoConectividad.SIN_CONEXION)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            BotonSecundario(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                texto = stringResource(R.string.boton_como_llegar),
                onClick = {
                    onComoLlegar()
                }
            )
            BotonSecundario(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                texto = stringResource(R.string.boton_compartir),
                onClick = {
                    onCompartir()
                }
            )
        }
    }
}
