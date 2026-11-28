package com.example.gastrovotedavidns

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.gastrovotedavidns.logic.calcularPrecio
import com.example.gastrovotedavidns.model.Bar
import com.example.gastrovotedavidns.model.TamanioTapa
import com.example.gastrovotedavidns.model.cargarCatalogo
import com.example.gastrovotedavidns.ui.components.BotonPrincipal
import com.example.gastrovotedavidns.ui.components.CabeceraSuperior
import com.example.gastrovotedavidns.ui.resenia.BarraProgreso
import com.example.gastrovotedavidns.ui.resenia.Cabecera
import com.example.gastrovotedavidns.ui.resenia.DialogoLimpiar
import com.example.gastrovotedavidns.ui.resenia.DialogoLogro
import com.example.gastrovotedavidns.ui.resenia.Resumen
import com.example.gastrovotedavidns.ui.resenia.TuReseniaBotones
import com.example.gastrovotedavidns.ui.resenia.TuReseniaCalidadPrecio
import com.example.gastrovotedavidns.ui.resenia.TuReseniaComentario
import com.example.gastrovotedavidns.ui.resenia.TuReseniaEstudiante
import com.example.gastrovotedavidns.ui.resenia.TuReseniaEtiquetas
import com.example.gastrovotedavidns.ui.resenia.TuReseniaMeGusta
import com.example.gastrovotedavidns.ui.resenia.TuReseniaPuntuacion
import com.example.gastrovotedavidns.ui.resenia.TuReseniaTamanio
import com.example.gastrovotedavidns.ui.ruta.RutaActivity
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteDavidNSTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = { // Establecemos la Cabecera superior, le pasamos el título y la acción a realizar
                        CabeceraSuperior(
                            titulo = stringResource(R.string.gastrovote),
                            onAtras = null
                        )
                    }) { innerPadding ->
                    PantallaResenia(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewResenia(){
    Scaffold(modifier = Modifier.fillMaxSize(),
        ) { innerPadding ->
        PantallaResenia(
            modifier = Modifier.padding(innerPadding)
        )
    }
}



@SuppressLint("LocalContextGetResourceValueCall") // He tenido que poner esta línea porque si no me daba un error al utilizar context para coger recursos de strings
@Composable
fun PantallaResenia(modifier: Modifier){

    //Sacamos el contexto de la app para usarlo en cosas como los Toast
    val context: Context = LocalContext.current

    val scrollState = rememberScrollState()

    val bares = remember { cargarCatalogo(context) }
    val numeroTotalBares = bares.size

    //Cambio la inicialización de las listas para que lo haga con el tamaño de los bares y lo pase a una lista mutable
    val barReseniado = remember { List(bares.size) { false }.toMutableStateList() }



    var mostrarLogroGastronomico by remember { mutableStateOf(false) }
    var logroMostrado by remember { mutableStateOf(false) }

    //LinearProgressIndicator para indicar cuantos bares llevamos reseñados
    val reseniados = barReseniado.count{ it }


    Column(modifier = modifier
        .verticalScroll(scrollState)
        .background(MaterialTheme.colorScheme.background)) {


        //Sección Cabecera
        Cabecera()

        //Barra de Progreso
        BarraProgreso(reseniados, numeroTotalBares)

        //Boton de Enlace a la Pantalla de la Ruta
        BotonPrincipal(
            texto = stringResource(R.string.ver_la_ruta),
            onClick = {
                val intent = Intent(context, RutaActivity::class.java)
                context.startActivity(intent) }
        )



        //Diálogo Logro Crítico Gastronomico, como no se hace nada extra solo se le pasa la acción onCerrar
        if (mostrarLogroGastronomico) {
            DialogoLogro(onCerrar = {
                mostrarLogroGastronomico = false
                logroMostrado = true
            })
        }




    }
}


