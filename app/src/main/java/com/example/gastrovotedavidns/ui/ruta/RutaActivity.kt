package com.example.gastrovotedavidns.ui.ruta

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.EXTRA_POSICION_BAR
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.model.cargarCatalogo
import com.example.gastrovotedavidns.ui.components.CabeceraSuperior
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
                            titulo = stringResource(R.string.la_ruta),
                            onAtras = { finish() }
                        )
                    }) { innerPadding ->
                    RutaActivity (modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Composable
fun RutaActivity(modifier:  Modifier){

    //Obtenemos la lista de los bares pasándole el contexto de la app
    val context = LocalContext.current
    val bares = remember { cargarCatalogo(context) }


    Column(modifier = modifier.verticalScroll(rememberScrollState()).padding(16.dp)) {
        //Sección Ficha del bar elegido
        bares.forEachIndexed { barActual, bar ->
            FichaRutaBar(
                bar = bares[barActual],
                reseniado = false,
                onClick = { // Al hacer clic en la ficha de un bar, hacemos una llamada a la actividad de detalle pasándole los datos del bar actual, en este caso la posición
                    val intent = Intent(context, DetalleBarActivity::class.java)
                    intent.putExtra(EXTRA_POSICION_BAR, barActual)
                    context.startActivity(intent)
                }
            )
        }
    }


}