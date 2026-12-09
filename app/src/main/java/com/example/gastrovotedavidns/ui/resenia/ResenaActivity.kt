package com.example.gastrovotedavidns.ui.resenia

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.example.gastrovotedavidns.EXTRA_POSICION_BAR
import com.example.gastrovotedavidns.EXTRA_RESUMEN
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.PreferenciasApp
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.model.TamanioTapa
import com.example.gastrovotedavidns.model.cargarCatalogo
import com.example.gastrovotedavidns.notificaciones.notificarResenia
import com.example.gastrovotedavidns.ui.components.CabeceraSuperior
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme

class ResenaActivity : ComponentActivity() {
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

        enableEdgeToEdge()
        setContent {
            GastroVoteDavidNSTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CabeceraSuperior(
                            titulo = stringResource(R.string.titulo_nueva_resenia),
                            onAtras = { onBackPressedDispatcher.onBackPressed() }
                        )
                    }) { innerPadding ->
                    ReseniaPantalla(bar = bar,
                        modifier = Modifier.padding(innerPadding),
                        onPublicar = { resumen -> // Cuando se pulse el boton de publicar, se recolectara el resumen y se le pasaran los datos a la pantalla anterior para poder cerrar la actividad
                            val datos = Intent().putExtra(EXTRA_RESUMEN,resumen)
                            setResult(RESULT_OK,datos)

                            val prefs = PreferenciasApp(this)

                            //Comprobamos si ya estaba reseñado
                            val estabaReseniado = prefs.estaReseniado(barActual)
                            //Cuando pulse publicar, se guardara en shared preferences que dicho bar ha sido reseniado
                            prefs.marcarReseniado(barActual)

                            if(prefs.notificacionesActivas()){ // Si tenenemos el permiso, lanzamos la notificacion
                                val total = bares.size
                                notificarResenia(this,prefs.totalReseniados(total),total, estabaReseniado, barActual, resumen)
                            }

                            finish()
                        },
                        onTerminar = { finish() }
                    )
                }
            }
        }
    }
}


@Composable
fun ReseniaPantalla(modifier : Modifier, bar : Bar, onPublicar: (String) -> Unit, onTerminar: () -> Unit){
    val context = LocalContext.current
    var tamanioSelected by rememberSaveable { mutableStateOf(TamanioTapa.TAPA) }
    var estrellaTuResenia by rememberSaveable { mutableIntStateOf(0) }
    val maxCaracteres = 200
    val sinPuntuar = stringResource(R.string.sin_puntuar)
    var textoEstrellas by rememberSaveable { mutableStateOf(sinPuntuar) }


    var calidadPrecio by rememberSaveable { mutableFloatStateOf(5f) }

    var vegetariana by rememberSaveable { mutableStateOf(false) }
    var sinGluten by rememberSaveable { mutableStateOf(false) }
    var picante by rememberSaveable { mutableStateOf(false) }

    var meGusta by rememberSaveable { mutableStateOf(false) }

    var descuentoEstudiante by rememberSaveable { mutableStateOf(false) }

    var comentarioResenia by rememberSaveable {mutableStateOf("")}

    var mostrarDialogoLimpiar by rememberSaveable { mutableStateOf(false) }

    var mostrarDialogoDescarte by rememberSaveable { mutableStateOf(false) }



    //Sacamos la función de limpiar para poder llamarla directamente, la ponemos dentro de aquí para que tenga acceso a las variables
    val limpiarFormulario: () -> Unit = {
        tamanioSelected = TamanioTapa.TAPA
        estrellaTuResenia = 0
        textoEstrellas = sinPuntuar
        calidadPrecio = 5f
        vegetariana = false
        sinGluten = false
        picante = false
        meGusta = false
        descuentoEstudiante = false
        comentarioResenia = ""
    }

    //Sacamos la función de publicar reseña aquí para que la podamos llamar, como no devuelve nada la podemos dejar dentro de la clase principal
    val publicarResenia: () -> Unit = {
        if (estrellaTuResenia == 0) {
            Toast.makeText(context, R.string.toast_puntua_antes_de_publicar, Toast.LENGTH_SHORT).show()
        } else {
            val resumen = construirResumen( // Obtenemos el string del resumen de manera directa, pasándole lo que necesita
                context = context, bar = bar, tamanio = tamanioSelected,
                estrellas = estrellaTuResenia, textoEstrellas = textoEstrellas,
                calidadPrecio = calidadPrecio, meGusta = meGusta,
                vegetariana = vegetariana, sinGluten = sinGluten, picante = picante,
                descuento = descuentoEstudiante, comentario = comentarioResenia
            )
            Toast.makeText(context, R.string.toast_resenia_publicada, Toast.LENGTH_SHORT).show()
            onPublicar(resumen)

        }
    }

    // Vemos si el codigo ha cambiado, para saber si tenemos que lanzar el diálogo de descarte
    val reseniaEmpezada = tamanioSelected != TamanioTapa.TAPA ||
            estrellaTuResenia > 0 ||
            calidadPrecio != 5f ||
            vegetariana || sinGluten || picante ||
            meGusta || descuentoEstudiante ||
            comentarioResenia.isNotBlank()


    val scrollState = rememberScrollState()


    Column(modifier = modifier.verticalScroll(scrollState)) {

        //Inicializamos el backhandler para tratar la vuelta atras del ondelete de una pantalla
        //Utilizamos condicion para saber si se tiene que activar o no, sino esta a true es como si no existiese
        BackHandler(enabled = reseniaEmpezada) {
            mostrarDialogoDescarte = true
        }


        //Sección Tu Reseña - Tamaño
        TuReseniaTamanio(tamanioSelected, onTamanioChange = {tamanioSelected = it})


        //Sección de puntuacion
        TuReseniaPuntuacion(estrellaTuResenia, textoEstrellas, onPuntuacionChange = {estrellas , texto -> estrellaTuResenia = estrellas
            textoEstrellas = texto})


        //Sección Calidad-Precio
        TuReseniaCalidadPrecio(calidadPrecio, onCalidadPrecioChange = {calidadPrecio = it})


        //Sección Tipos / Vegetariana / Sin gluten / picante
        //Cambio el Row por un FlowRow para que se adapte de manera correcta y se baje abajo cuando sea necesario
        TuReseniaEtiquetas(vegetariana, sinGluten, picante,onEtiquetasChange = { nuevaVegetariana, nuevaSinGluten, nuevaPicante ->
            vegetariana = nuevaVegetariana
            sinGluten = nuevaSinGluten
            picante = nuevaPicante
        })


        //Sección Me gusta
        TuReseniaMeGusta(meGusta, onGustaChange = {meGusta = it})


        //Sección Descuento Estudiante
        TuReseniaEstudiante(descuentoEstudiante, onEstudianteChange = {descuentoEstudiante = it})

        //Sección Comentario (Opcional)
        TuReseniaComentario(comentarioResenia, maxCaracteres, onComentarioChange = {comentarioResenia = it})

        //Sección de los botones
        TuReseniaBotones(
            onLimpiar = { mostrarDialogoLimpiar = true },
            onPublicar = publicarResenia
        )

        //Diálogo Limpiar, le pasamos lo que tiene que hacer si pulsa el botón de confirmar o el de cancelar
        if (mostrarDialogoLimpiar) {
            DialogoLimpiar(
                onConfirmar = {
                    limpiarFormulario()
                    mostrarDialogoLimpiar = false
                    Toast.makeText(context, R.string.toast_formulario_limpio, Toast.LENGTH_SHORT).show()
                },
                onCancelar = { mostrarDialogoLimpiar = false }
            )
        }

        //Añadimos la seccion para controlar lo que pasa con el diálogo de descartar la reseña empezada, para saber si se continua o no
        if (mostrarDialogoDescarte) {
            DialogoDescarte(
                onDescartar = {
                    mostrarDialogoDescarte = false
                    onTerminar()
                },
                onSeguir = { mostrarDialogoDescarte = false }
            )
        }



    }




}