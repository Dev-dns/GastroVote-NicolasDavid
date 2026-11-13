package com.example.gastrovotedavidns.ui.detalleBar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.ui.components.BotonSecundario

@Composable
fun BotonesIntents() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        BotonSecundario(
            texto = stringResource(R.string.llamar),
            onClick = {}
        )
        BotonSecundario(
            texto = stringResource(R.string.string_web),
            onClick = {}
        )
    }
    Row() {
        BotonSecundario(
            texto = stringResource(R.string.c_mo_llegar),
            onClick = {}
        )
        BotonSecundario(
            texto = stringResource(R.string.compartir),
            onClick = {}
        )
    }
}
