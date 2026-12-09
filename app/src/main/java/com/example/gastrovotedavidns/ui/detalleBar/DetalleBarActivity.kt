package com.example.gastrovotedavidns.ui.detalleBar

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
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
import com.example.gastrovotedavidns.EXTRA_POSICION_BAR
import com.example.gastrovotedavidns.EXTRA_RESUMEN
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.PreferenciasApp
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.model.TipoConectividad
import com.example.gastrovotedavidns.model.cargarCatalogo
import com.example.gastrovotedavidns.red.conexionDispositivo
import com.example.gastrovotedavidns.ui.components.BotonPrincipal
import com.example.gastrovotedavidns.ui.components.CabeceraSuperior
import com.example.gastrovotedavidns.ui.components.EstadoConexion
import com.example.gastrovotedavidns.ui.components.FichaBar
import com.example.gastrovotedavidns.ui.components.TituloSeccion
import com.example.gastrovotedavidns.ui.resenia.ResenaActivity
import com.example.gastrovotedavidns.ui.resenia.Resumen
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme

class DetalleBarActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //En esta parte leeremos los datos que nos ha mandado la activado de ruta, le asignamos un valor default de -1
        val barActual = intent.getIntExtra(EXTRA_POSICION_BAR,-1)

        val bares = cargarCatalogo(this) //Recibimos los bares pasándole this como contexto

        //Comprobamos si el bar actual es valido, si no lo es terminamos la pantalla
        if(barActual !in bares.indices){
            finish()
            return
        }

        val bar = bares[barActual]

        //Recogemos el estado vale,
        val resumenInicial = intent.getStringExtra(EXTRA_RESUMEN) // será null si venimos de la ruta

        enableEdgeToEdge()
        setContent {
            GastroVoteDavidNSTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CabeceraSuperior(
                            titulo = bar.nombre,
                            onAtras = { finish() }
                        )
                    }) { innerPadding ->
                    DetalleBar (
                        modifier = Modifier.padding(innerPadding), bar = bar, posicion = barActual, conexion, resumenInicial = resumenInicial
                    )
                }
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
fun DetalleBar(modifier: Modifier, bar: Bar, posicion: Int, conexion: TipoConectividad, resumenInicial: String?){
    val context: Context = LocalContext.current



    val scrollState = rememberScrollState()
    val prefs = remember { PreferenciasApp(context) }

    var esFavorito by remember { mutableStateOf(prefs.esFavorito(posicion)) }


    //Variable para gestionar el estado de mi resumen, que esta conectada con el lanzador para recibir el valor del resumen
    var miResumen by rememberSaveable { mutableStateOf(resumenInicial) }

    //Declaremos el lanzador que nos servira para obtener de vuelta el valor del resumen
    val lanzadorResenia = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { resultado ->
        if (resultado.resultCode == Activity.RESULT_OK) {
            miResumen = resultado.data?.getStringExtra(EXTRA_RESUMEN)
        }
    }


    Column(modifier = modifier
        .fillMaxWidth()
        .padding(16.dp).verticalScroll(scrollState),verticalArrangement = Arrangement.spacedBy(16.dp)) {
        FichaBar(
            bar = bar,
            esFavorito = esFavorito,
            onFavoritoClick = {
                esFavorito = prefs.cambiarFavorito(posicion)
                if(esFavorito){
                    Toast.makeText(context, R.string.toast_anadido_favoritos, Toast.LENGTH_SHORT).show()
                }else{
                    Toast.makeText(context, R.string.toast_quitado_favoritos, Toast.LENGTH_SHORT).show()
                }
            }
        )

        ContactoBar(bar)

        EstadoConexion(conexion,modifier = Modifier.padding(12.dp))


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

        TituloSeccion(stringResource(R.string.titulo_tu_resenia))




        Resumen(miResumen ?: stringResource(R.string.sin_resenia_todavia))


        BotonPrincipal(
            texto = stringResource(R.string.boton_escribir_resenia),
            onClick = {
                val intent = Intent(context, ResenaActivity::class.java)
                intent.putExtra(EXTRA_POSICION_BAR, posicion)
                lanzadorResenia.launch(intent)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )





    }
}


