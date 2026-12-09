package com.example.gastrovotedavidns.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.database.entidades.Bar



@Composable
fun FichaBar(
    bar: Bar,
    esFavorito: Boolean,
    onFavoritoClick: () -> Unit
) {
    Card(
        modifier = Modifier.padding(12.dp).fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.secondary)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(bar.tapa, style = MaterialTheme.typography.titleMedium)
                Icon(
                    painter = painterResource(if (esFavorito) R.drawable.heart else R.drawable.heart_outline),
                    contentDescription = stringResource(R.string.descripcion_corazon_favorito),
                    modifier = Modifier.clickable(onClick = onFavoritoClick),
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
            Text(bar.descripcionTapa, style = MaterialTheme.typography.bodySmall)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(R.string.formato_precio, bar.precioTapa), style = MaterialTheme.typography.bodyMedium)
                Row(modifier = Modifier.padding(start = 20.dp)) {
                    repeat(5) { index ->
                        Icon(
                            painter = painterResource(if (index >= bar.estrellasTapa) R.drawable.star_outline else R.drawable.star),
                            contentDescription = stringResource(R.string.descripcion_estrella),
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }
    }
}