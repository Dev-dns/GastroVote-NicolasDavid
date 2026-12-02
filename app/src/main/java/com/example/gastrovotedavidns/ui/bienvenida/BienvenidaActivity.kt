package com.example.gastrovotedavidns.ui.bienvenida

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.PreferenciasApp
import com.example.gastrovotedavidns.ui.components.BotonPrincipal
import com.example.gastrovotedavidns.ui.components.BotonSecundario
import com.example.gastrovotedavidns.ui.components.CabeceraSuperior
import com.example.gastrovotedavidns.ui.components.EtiquetaCampo
import com.example.gastrovotedavidns.ui.components.TituloSeccion
import com.example.gastrovotedavidns.ui.resenia.Cabecera
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme

class BienvenidaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            GastroVoteDavidNSTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CabeceraSuperior(
                            titulo = stringResource(R.string.titulo_bienvenida),
                            onAtras = null
                        )
                    }) { innerPadding ->
                    PantallaBienvenida(modifier = Modifier.padding(innerPadding), onContinuar = {finish()})
                }
            }
        }
    }

}

@Composable
fun PantallaBienvenida(modifier : Modifier, onContinuar: () -> Unit){

    val context = LocalContext.current

    val scrollState = rememberScrollState()
    val prefs = remember { PreferenciasApp(context) }
    var nombre by rememberSaveable { mutableStateOf("") }

    Column(modifier = modifier.verticalScroll(scrollState)) {

        Cabecera()

        TituloSeccion(stringResource(R.string.texto_bienvenida))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nuevoTexto ->
                nombre = nuevoTexto
            },
            label = { Text(stringResource(id = R.string.etiqueta_nombre))},
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )


        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .height(IntrinsicSize.Min)
        ) {
            BotonSecundario(onClick = {
                prefs.marcarBienvenidaVista()
                onContinuar()
            }, modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
            , texto = (stringResource(R.string.boton_ahora_no)))

            BotonPrincipal(
                stringResource(R.string.boton_continuar_bienvenida),
                onClick = {
                    prefs.guardarNombre(nombre.trim())
                    prefs.marcarBienvenidaVista()
                    onContinuar()
                },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
        }

    }
}

