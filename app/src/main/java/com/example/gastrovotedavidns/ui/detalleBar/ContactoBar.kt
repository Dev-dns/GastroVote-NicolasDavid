package com.example.gastrovotedavidns.ui.detalleBar

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.database.entidades.Bar

@Composable
fun ContactoBar(bar: Bar) {
    Row() {
        Text(stringResource(R.string.formato_contacto, bar.direccionBar, bar.telefonoBar))
    }
}