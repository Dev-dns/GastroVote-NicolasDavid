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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.EXTRA_POSICION_BAR
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.PreferenciasApp
import com.example.gastrovotedavidns.model.cargarCatalogo
import com.example.gastrovotedavidns.model.totalBares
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
                            titulo = stringResource(R.string.titulo_ruta),
                            onAtras = { finish() }
                        )
                    }) { innerPadding ->
                    PantallaRuta(modifier = Modifier.padding(innerPadding), reseniados = reseniados, favoritos = favoritos)
                }
            }
        }
    }

    //Declaramos una lista de booleanos para obtener los bares qeu hayan sido reseñados, para que cada vez que se recree la actividad, se vuelva a recargar esta lista para comprobar cambios
    private var reseniados by mutableStateOf(listOf<Boolean>())
    //Recogemos tambien los favoritos para poder mostrar los corazones
    private var favoritos by mutableStateOf(listOf<Boolean>())


    //En el metodo onResume, llamamos para que obtenga el resultado de los bares que estan reseniados y favoritos para que se vea el check en su ficha
    override fun onResume() {
        super.onResume()
        val prefs = PreferenciasApp(this)
        val total = totalBares(this)
        reseniados = List(total) { posicion -> prefs.estaReseniado(posicion) }
        favoritos = List(total) { posicion -> prefs.esFavorito(posicion) }
    }

}


@Composable
fun PantallaRuta(modifier: Modifier, reseniados: List<Boolean>, favoritos: List<Boolean>){

    //Obtenemos la lista de los bares pasándole el contexto de la app
    val context = LocalContext.current
    val bares = remember { cargarCatalogo(context) }


    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        //Sección Ficha del bar elegido
        bares.forEachIndexed { barActual, bar ->
            FichaRutaBar(
                bar = bar,
                reseniado =  reseniados.getOrElse(barActual) { false }, // Sacamos si el bar este reseniado, sino no coge nada, se pone false
                favorito = favoritos.getOrElse(barActual){false},
                onClick = { // Al hacer clic en la ficha de un bar, hacemos una llamada a la actividad de detalle pasándole los datos del bar actual, en este caso la posición
                    val intent = Intent(context, DetalleBarActivity::class.java)
                    intent.putExtra(EXTRA_POSICION_BAR, barActual)
                    context.startActivity(intent)
                }
            )
        }
    }


}