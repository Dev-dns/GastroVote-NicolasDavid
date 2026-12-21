package com.example.gastrovotedavidns.ui.favoritos

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gastrovotedavidns.EXTRA_ID_BAR
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.ui.components.FichaRutaBar
import com.example.gastrovotedavidns.ui.detalleBar.DetalleBarActivity

@Composable
fun PantallaFavoritos(modifier : Modifier, viewModel: FavoritosViewModel = viewModel()){

    val favoritos by viewModel.favoritos.collectAsState()
    val context = LocalContext.current

    if(favoritos.isEmpty()){
        Text(
            text = stringResource(R.string.sin_favoritos),
            modifier = modifier.padding(16.dp)
        )
    }else{
        LazyColumn(
            modifier = modifier,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(favoritos, key = { it.bar.id }){ barConResenias ->
                val resenias = barConResenias.resenia
                FichaRutaBar(
                    bar = barConResenias.bar,
                    reseniado = resenias.isNotEmpty(),
                    media = if (resenias.isEmpty()) null else resenias.map { it.puntuacion }.average(),
                    onClick = {
                        val intent = Intent(context, DetalleBarActivity::class.java)
                        intent.putExtra(EXTRA_ID_BAR, barConResenias.bar.id)
                        context.startActivity(intent)
                    }
                )
            }
        }
    }
}
