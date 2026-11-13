package com.example.gastrovotedavidns.ui.detalleBar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.EXTRA_POSICION_BAR
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.ui.components.FichaBar
import com.example.gastrovotedavidns.model.Bar
import com.example.gastrovotedavidns.model.cargarCatalogo
import com.example.gastrovotedavidns.ui.components.BotonSecundario
import com.example.gastrovotedavidns.ui.theme.BotonSecundario
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme

class DetalleBarActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //En esta parte leeremos los datos que nos ha mandado la activado de ruta, le asignamos un valor default de -1
        val barActual = intent.getIntExtra(EXTRA_POSICION_BAR,-1)

        val bares = cargarCatalogo(this) //Recibimos los bares pasandole this como contexto

        //Comprobamos si el baractual es valido, si no lo es terminamos la pantalla
        if(barActual !in bares.indices){
            finish()
            return
        }

        val bar = bares[barActual]

        enableEdgeToEdge()
        setContent {
            GastroVoteDavidNSTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DetalleBar (
                        bar = bar, modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun DetalleBar(modifier:  Modifier, bar : Bar){
    Column(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        FichaBar(
            bar = bar,
            esFavorito = false,
            onFavoritoClick = {}
        )

        ContactoBar(bar)

        BotonesIntents()

    }
}


