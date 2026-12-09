package com.example.gastrovotedavidns.ui.ruta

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

//Usaremos este componente para representar los bares dentro de la pantalla de la ruta
@Composable
fun FichaRutaBar(bar : Bar, reseniado : Boolean,favorito : Boolean,  onClick : () ->Unit){
    Card( //Utilizamos una card como en la ficha
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.secondary)
    ){
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {   // en un Row, weight reparte el ANCHO
                Text(bar.nombre, style = MaterialTheme.typography.titleMedium)
                Text(bar.tapa, style = MaterialTheme.typography.bodyMedium)
            }
            //Iconos de favorito y reseñado, juntos a la derecha y separados del texto
            Row(
                modifier = Modifier.padding(start = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (favorito) {
                    Icon(
                        painter = painterResource(R.drawable.heart),
                        contentDescription = stringResource(R.string.descripcion_corazon_favorito),
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
                if (reseniado) {
                    Icon(
                        painter = painterResource(R.drawable.checkmark),
                        contentDescription = stringResource(R.string.descripcion_icono_reseniado),
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }

        }
    }
}