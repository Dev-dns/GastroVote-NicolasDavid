package com.example.gastrovotedavidns.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.model.TipoConectividad
import com.example.gastrovotedavidns.ui.theme.ConexionDatosFondo
import com.example.gastrovotedavidns.ui.theme.ConexionDatosTexto
import com.example.gastrovotedavidns.ui.theme.ConexionWifiFondo
import com.example.gastrovotedavidns.ui.theme.ConexionWifiTexto
import com.example.gastrovotedavidns.ui.theme.SinConexionFondo
import com.example.gastrovotedavidns.ui.theme.SinConexionTexto

@Composable
fun EstadoConexion(conexion: TipoConectividad, modifier: Modifier = Modifier) {
    // Elegimos el color del fondo y del texto según el tipo de conexión
    val (fondo, colorTexto) = when (conexion) {
        TipoConectividad.WIFI -> ConexionWifiFondo to ConexionWifiTexto
        TipoConectividad.DATOS -> ConexionDatosFondo to ConexionDatosTexto
        TipoConectividad.SIN_CONEXION -> SinConexionFondo to SinConexionTexto
    }

    Row(
        modifier = modifier
            .background(fondo, RoundedCornerShape(50))
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Punto de color que indica el estado, a conjunto con el color
        Box(Modifier.size(10.dp).background(colorTexto, CircleShape))
        Text(
            stringResource(conexion.textoRes),
            color = colorTexto,
            style = MaterialTheme.typography.labelLarge
        )
    }
}