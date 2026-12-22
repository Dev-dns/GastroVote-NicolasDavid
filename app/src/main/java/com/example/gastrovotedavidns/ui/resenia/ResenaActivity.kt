package com.example.gastrovotedavidns.ui.resenia

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gastrovotedavidns.EXTRA_ID_BAR
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.logic.calcularPrecio
import com.example.gastrovotedavidns.model.TamanioTapa
import com.example.gastrovotedavidns.ui.components.CabeceraSuperior
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme
import kotlin.collections.listOfNotNull

class ResenaActivity : ComponentActivity() {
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
                    ReseniaPantalla(
                        onPublicar = { resumen -> // Cuando se pulse el boton de publicar, se recolectara el resumen y se le pasaran los datos a la pantalla anterior para poder cerrar la actividad

                        },
                        onTerminar = { finish() }
                    )
            }
        }
    }
}


@Composable
fun ReseniaPantalla(onPublicar: (String) -> Unit, onTerminar: () -> Unit,viewModel: ReseniaViewModel = viewModel()){

    val barConResenias by viewModel.barConResenias.collectAsState()
    val logros by viewModel.logrosNuevos.collectAsState()
    val guardado by viewModel.guardado.collectAsState()


    val reseniaEditar by viewModel.reseniaEditar.collectAsState()
    var cargada by rememberSaveable { mutableStateOf(false) }



    //Si no hay logros por guardar
    LaunchedEffect(guardado) {
        if (guardado && logros.isEmpty()) {
            onTerminar()
        }
    }


    val textoVegetariana = stringResource(R.string.vegetariana)
    val textoSinGluten = stringResource((R.string.sin_gluten))
    val textoPicante = stringResource( (R.string.picante))

    val context = LocalContext.current
    val dispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

    var tamanioSelected by rememberSaveable { mutableStateOf(TamanioTapa.TAPA) }
    var estrellaTuResenia by rememberSaveable { mutableIntStateOf(0) }
    val maxCaracteres = 200


    var calidadPrecio by rememberSaveable { mutableFloatStateOf(5f) }

    var vegetariana by rememberSaveable { mutableStateOf(false) }
    var sinGluten by rememberSaveable { mutableStateOf(false) }
    var picante by rememberSaveable { mutableStateOf(false) }

    var meGusta by rememberSaveable { mutableStateOf(false) }

    var descuentoEstudiante by rememberSaveable { mutableStateOf(false) }

    var comentarioResenia by rememberSaveable {mutableStateOf("")}

    var mostrarDialogoLimpiar by rememberSaveable { mutableStateOf(false) }

    var mostrarDialogoDescarte by rememberSaveable { mutableStateOf(false) }

    //Para cargar los datos de la resenia, cuando venimos de editar
    LaunchedEffect(reseniaEditar, barConResenias) {
        val resenia = reseniaEditar
        val bar = barConResenias?.bar
        if (!cargada && resenia != null && bar != null) {
            val tamanio = TamanioTapa.valueOf(resenia.tamanio)
            val etiquetas = resenia.etiquetas.split(", ")

            tamanioSelected = tamanio
            estrellaTuResenia = resenia.puntuacion
            calidadPrecio = resenia.calidadPrecio.toFloat()
            vegetariana = textoVegetariana in etiquetas
            sinGluten = textoSinGluten in etiquetas
            picante = textoPicante in etiquetas
            meGusta = resenia.meGusta
            comentarioResenia = resenia.comentario
            descuentoEstudiante = resenia.precioFinal < bar.precioTapa * tamanio.multiplicador
            cargada = true
        }
    }



    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CabeceraSuperior(
                titulo = stringResource(R.string.titulo_nueva_resenia),
                onAtras = { dispatcher?.onBackPressed() } // Para que salga el dialogo de cancelar
            )
        }
    ) { innerPadding ->
        val datos = barConResenias
        if(datos == null){
            //Si todavia no nos han llegado los datos, mostramos un circulo de carga
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }else{


            //Sacamos la función de limpiar para poder llamarla directamente, la ponemos dentro de aquí para que tenga acceso a las variables
            val limpiarFormulario: () -> Unit = {
                tamanioSelected = TamanioTapa.TAPA
                estrellaTuResenia = 0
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
                    
                    viewModel.publicar(
                        fecha = System.currentTimeMillis(),
                        tamanio = tamanioSelected.name,
                        precioFinal = calcularPrecio(
                            precio = datos.bar.precioTapa,
                            cantidad = tamanioSelected.multiplicador,
                            descuento = descuentoEstudiante
                        ),
                        puntuacion = estrellaTuResenia,
                        calidadPrecio = calidadPrecio.toInt(),
                        etiquetas = listOfNotNull(
                            if (vegetariana) textoVegetariana else null,
                            if (sinGluten) textoSinGluten else null,
                            if (picante) textoPicante else null
                            ).joinToString(", "),
                        meGusta = meGusta,
                        comentario = comentarioResenia
                    )
                    Toast.makeText(context, R.string.toast_resenia_publicada, Toast.LENGTH_SHORT).show()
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


            Column(modifier = Modifier.padding(innerPadding).verticalScroll(scrollState)) {

                //Inicializamos el backhandler para tratar la vuelta atras del ondelete de una pantalla
                //Utilizamos condicion para saber si se tiene que activar o no, sino esta a true es como si no existiese
                BackHandler(enabled = reseniaEmpezada) {
                    mostrarDialogoDescarte = true
                }


                //Sección Tu Reseña - Tamaño
                TuReseniaTamanio(tamanioSelected, onTamanioChange = {tamanioSelected = it})


                //Sección de puntuacion
                TuReseniaPuntuacion(estrellaTuResenia, onPuntuacionChange = { estrellaTuResenia = it })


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

                //Mostramos el Logro hay logros por guardar
                if (guardado && logros.isNotEmpty()) {
                    DialogoLogro(logros, onCerrar = onTerminar)
                }


            }
    }



    }




}