package com.example.gastrovotedavidns.ui.ruta

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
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
import com.example.gastrovotedavidns.ui.components.CabeceraSuperior
import com.example.gastrovotedavidns.ui.components.FichaRutaBar
import com.example.gastrovotedavidns.ui.detalleBar.DetalleBarActivity
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme

class RutaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()



        setContent {
            GastroVoteDavidNSTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CabeceraSuperior(
                            titulo = stringResource(R.string.titulo_ruta),
                            onAtras = { finish() }
                        )
                    }) { innerPadding ->
                    PantallaRuta(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }



}


@Composable
fun PantallaRuta(modifier: Modifier, viewModel: RutaViewModel = viewModel()) {

    val baresConResenias by viewModel.baresConResenias.collectAsState()
    val context = LocalContext.current

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(baresConResenias, key = { it.bar.id }) { barConResenias ->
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