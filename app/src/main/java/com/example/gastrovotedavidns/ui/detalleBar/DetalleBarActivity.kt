package com.example.gastrovotedavidns.ui.detalleBar

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gastrovotedavidns.EXTRA_ID_BAR
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.model.TipoConectividad
import com.example.gastrovotedavidns.red.conexionDispositivo
import com.example.gastrovotedavidns.ui.components.BotonPrincipal
import com.example.gastrovotedavidns.ui.components.CabeceraSuperior
import com.example.gastrovotedavidns.ui.components.EstadoConexion
import com.example.gastrovotedavidns.ui.components.FichaBar
import com.example.gastrovotedavidns.ui.components.TarjetaResenia
import com.example.gastrovotedavidns.ui.components.TituloSeccion
import com.example.gastrovotedavidns.ui.resenia.DialogoLogro
import com.example.gastrovotedavidns.ui.resenia.ResenaActivity
import com.example.gastrovotedavidns.ui.resenia.Resumen
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme

class DetalleBarActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //En esta parte leeremos los datos que nos ha mandado la activado de ruta, le asignamos un valor default de -1
        val barActual = intent.getIntExtra(EXTRA_ID_BAR,-1)

        if (barActual == -1) {
            finish()
            return
        }

        enableEdgeToEdge()
        setContent {
            GastroVoteDavidNSTheme {
                DetalleBar (
                     conexion =  conexion, onAtras = {finish()}
                )
            }
        }
    }

    private var conexion by mutableStateOf(TipoConectividad.SIN_CONEXION)
    override fun onResume() {
        super.onResume()
        conexion = conexionDispositivo(this)
    }

}


@Composable
fun DetalleBar(conexion: TipoConectividad,viewModel: DetalleBarViewModel = viewModel(), onAtras : () -> Unit){

    val barConResenias by viewModel.barConResenias.collectAsState()
    val media by viewModel.media.collectAsState()

    val logros by viewModel.logrosNuevos.collectAsState()

    val context: Context = LocalContext.current
    val scrollState = rememberScrollState()


    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CabeceraSuperior(
                titulo = barConResenias?.bar?.nombre ?: "",
                onAtras = onAtras
            )
        }
    ) { innerPadding ->
        val datos = barConResenias
        if (datos == null) {
            //Si todavia no nos han llegado los datos, mostramos un circulo de carga
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            val bar = datos.bar
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth()
                    .padding(16.dp)
                    .verticalScroll(scrollState),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                FichaBar(
                    bar = bar,
                    media = media,
                    onFavoritoClick = {
                        val mensaje = if (bar.favorito) R.string.toast_quitado_favoritos
                        else R.string.toast_anadido_favoritos
                        viewModel.cambiarFavorito()
                        Toast.makeText(context, mensaje, Toast.LENGTH_SHORT).show()
                    }
                )

                ContactoBar(bar)
                EstadoConexion(conexion, modifier = Modifier.padding(12.dp))

                BotonesIntents(conexion = conexion,onLlamar = { accionBotonLlamar(context, bar.telefonoBar)}, onWeb = {accionBotonAbrirWeb(
                    context = context,
                    web = bar.webBar
                )}, onCompartir = {accionBotonCompartir(
                    context = context,
                    bar = bar
                )}, onComoLlegar = {accionBotonComoLlegar(
                    context = context,
                    direccion = bar.direccionBar
                )})

                TituloSeccion(stringResource(R.string.titulo_tus_resenias))

                if (datos.resenia.isEmpty()) {
                    Resumen(stringResource(R.string.sin_resenia_todavia))
                } else {
                    datos.resenia.forEach { resenia ->
                        TarjetaResenia(resenia)
                    }
                }

                BotonPrincipal(
                    texto = stringResource(R.string.boton_escribir_resenia),
                    onClick = {
                        val intent = Intent(context, ResenaActivity::class.java)
                        intent.putExtra(EXTRA_ID_BAR, bar.id)
                        context.startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth().padding(16.dp)
                )

                //Si cerramos, quitarmos todos los logros
                if (logros.isNotEmpty()) {
                    DialogoLogro(logros, onCerrar = {viewModel.vaciarLogros()})
                }
            }

        }
    }

}


