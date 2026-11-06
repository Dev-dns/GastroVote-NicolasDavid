package com.example.gastrovotedavidns

import android.annotation.SuppressLint
import android.content.Context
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
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.gastrovotedavidns.logic.calcularPrecio
import com.example.gastrovotedavidns.model.Bar
import com.example.gastrovotedavidns.model.TamanioTapa
import com.example.gastrovotedavidns.model.crearListaBares
import com.example.gastrovotedavidns.ui.resenia.BarraProgreso
import com.example.gastrovotedavidns.ui.resenia.Cabecera
import com.example.gastrovotedavidns.ui.resenia.DialogoLimpiar
import com.example.gastrovotedavidns.ui.resenia.DialogoLogro
import com.example.gastrovotedavidns.ui.resenia.ElegirBar
import com.example.gastrovotedavidns.ui.resenia.FichaBar
import com.example.gastrovotedavidns.ui.resenia.Resumen
import com.example.gastrovotedavidns.ui.resenia.TuReseniaBotones
import com.example.gastrovotedavidns.ui.resenia.TuReseniaCalidadPrecio
import com.example.gastrovotedavidns.ui.resenia.TuReseniaComentario
import com.example.gastrovotedavidns.ui.resenia.TuReseniaEstudiante
import com.example.gastrovotedavidns.ui.resenia.TuReseniaEtiquetas
import com.example.gastrovotedavidns.ui.resenia.TuReseniaMeGusta
import com.example.gastrovotedavidns.ui.resenia.TuReseniaPuntuacion
import com.example.gastrovotedavidns.ui.resenia.TuReseniaTamanio
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteDavidNSTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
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
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        PantallaResenia(
            modifier = Modifier.padding(innerPadding)
        )
    }
}



@SuppressLint("LocalContextGetResourceValueCall") // He tenido que poner esta línea porque si no me daba un error al utilizar context para coger recursos de strings
@Composable
fun PantallaResenia(modifier: Modifier){



    val scrollState = rememberScrollState()
    val arrayBares: Array<String> = stringArrayResource(R.array.lista_bares)
    val arrayTapas: Array<String> = stringArrayResource(R.array.lista_tapas)
    val arrayDescripciones: Array<String> = stringArrayResource(R.array.descripciones_tapas)
    val arrayPrecios: Array<String> = stringArrayResource(R.array.precios_tapas)
    val arrayEstrellas: Array<String> = stringArrayResource(R.array.puntuaciones_tapas)

    val bares = remember {crearListaBares(arrayBares,arrayTapas,arrayDescripciones,arrayPrecios,arrayEstrellas)}
    val numeroTotalBares = bares.size
    var posicionBar by remember { mutableIntStateOf(0) }
    val barActual = bares[posicionBar]

    //Cambio la inicialización de las listas para que lo haga con el tamaño de los bares y lo pase a una lista mutable
    val gustaTapas = remember { List(bares.size) { false }.toMutableStateList() }
    val barReseniado = remember { List(bares.size) { false }.toMutableStateList() }


    var tamanioSelected by remember { mutableStateOf(TamanioTapa.TAPA) }




    var textoEstrellas by remember { mutableStateOf("") }
    var estrellaTuResenia by remember { mutableIntStateOf(0) }

    var calidadPrecio by remember { mutableFloatStateOf(5f) }

    var vegetariana by remember { mutableStateOf(false) }
    var sinGluten by remember { mutableStateOf(false) }
    var picante by remember { mutableStateOf(false) }

    var meGusta by remember { mutableStateOf(false) }

    var descuentoEstudiante by remember { mutableStateOf(false) }

    var comentarioResenia by remember {mutableStateOf("")}
    val maxCaracteres = 200

    var mostrarDialogoLimpiar by remember { mutableStateOf(false) }

    var resumen by remember { mutableStateOf("") }


    //Sacamos el contexto de la app para usarlo en cosas como los Toast
    val context: Context = LocalContext.current


    var mostrarLogroGastronomico by remember { mutableStateOf(false) }
    var logroMostrado by remember { mutableStateOf(false) }

    //LinearProgressIndicator para indicar cuantos bares llevamos reseñados
    val reseniados = barReseniado.count{ it }

    val sinPuntuar = stringResource(R.string.sin_puntuar)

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
        resumen = ""
    }

    //Sacamos la función de publicar reseña aquí para que la podamos llamar, como no devuelve nada la podemos dejar dentro de la clase principal
    val publicarResenia: () -> Unit = {
        if (estrellaTuResenia == 0) {
            Toast.makeText(context, R.string.punt_a_la_tapa_antes_de_publicar, Toast.LENGTH_SHORT).show()
        } else {
            barReseniado[posicionBar] = true
            resumen = construirResumen( // Obtenemos el string del resumen de manera directa, pasándole lo que necesita
                context = context, bar = barActual, tamanio = tamanioSelected,
                estrellas = estrellaTuResenia, textoEstrellas = textoEstrellas,
                calidadPrecio = calidadPrecio, meGusta = meGusta,
                vegetariana = vegetariana, sinGluten = sinGluten, picante = picante,
                descuento = descuentoEstudiante, comentario = comentarioResenia
            )
            Toast.makeText(context, R.string.rese_a_publicada, Toast.LENGTH_SHORT).show()
            if (barReseniado.count { it } >= 3 && !logroMostrado) mostrarLogroGastronomico = true // Calculamos de manera directa la cantidad de bares reseñados para ver si tenemos que mostrar el logro
        }
    }


    Column(modifier = modifier
        .verticalScroll(scrollState)
        .background(MaterialTheme.colorScheme.background)) {


        //Sección Cabecera
        Cabecera()

        //Sección elegir el bar
        ElegirBar(
            nombre = barActual.nombre,
            posicion = posicionBar,
            onAnterior = {
                posicionBar = if (posicionBar > 0) posicionBar - 1 else numeroTotalBares - 1; limpiarFormulario() // Cada vez que se pulse el botón se limpia el formulario, pues es un bar nuevo
            },
            onSiguiente = {
                posicionBar = if (posicionBar < numeroTotalBares - 1) posicionBar + 1 else 0;limpiarFormulario()
            }
        )

        //Sección Ficha del bar elegido
        FichaBar(
            bar = barActual,
            esFavorito = gustaTapas[posicionBar],
            onFavoritoClick = {
                gustaTapas[posicionBar] = !gustaTapas[posicionBar]
                val mensaje = if (gustaTapas[posicionBar]) R.string.a_adido_a_favoritos else R.string.quitado_de_favoritos
                Toast.makeText(context, mensaje, Toast.LENGTH_SHORT).show()
            }
        )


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

        //Sección Resumen
        Resumen(resumen)

        //Barra de Progreso
        BarraProgreso(reseniados, numeroTotalBares)

        //Diálogo Logro Crítico Gastronomico, como no se hace nada extra solo se le pasa la acción onCerrar
        if (mostrarLogroGastronomico) {
            DialogoLogro(onCerrar = {
                mostrarLogroGastronomico = false
                logroMostrado = true
            })
        }

        //Diálogo Limpiar, le pasamos lo que tiene que hacer si pulsa el botón de confirmar o el de cancelar
        if (mostrarDialogoLimpiar) {
            DialogoLimpiar(
                onConfirmar = {
                    limpiarFormulario()
                    mostrarDialogoLimpiar = false
                    Toast.makeText(context, R.string.formulario_limpio, Toast.LENGTH_SHORT).show()
                },
                onCancelar = { mostrarDialogoLimpiar = false }
            )
        }


    }
}



//Sacamos la lógica que teníamos dentro del botón de publicar reseña aquí, para tenerlo modularizado, usamos la misma lógica, pero la sacamos para poder llamarla desde cualquier parte, tiene que recibir todas las variables con la que trabajará
fun construirResumen(
    context: Context, bar: Bar, tamanio: TamanioTapa,
    estrellas: Int, textoEstrellas: String, calidadPrecio: Float, meGusta: Boolean,
    vegetariana: Boolean, sinGluten: Boolean, picante: Boolean,
    descuento: Boolean, comentario: String
): String {
    val cantidad = tamanio.multiplicador
    val precio = bar.precioTapa
    val subtotal = precio * cantidad
    val precioFinal = calcularPrecio(precio, cantidad, descuento)

    val gusta = context.getString(if (meGusta) R.string.si else R.string.no)
    val etiquetas = listOfNotNull(
        if (vegetariana) context.getString(R.string.vegetariana) else null,
        if (sinGluten) context.getString(R.string.sin_gluten) else null,
        if (picante) context.getString(R.string.picante) else null
    ).joinToString(", ").ifEmpty { context.getString(R.string.ninguna) }

    var texto = ""
    texto += context.getString(R.string.resumen_linea_tapa_bar, bar.tapa, bar.nombre)
    texto += context.getString(R.string.resumen_linea_tamanio, context.getString(tamanio.nombreRes), estrellas, textoEstrellas)
    texto += context.getString(R.string.resumen_linea_calidad_gusta, calidadPrecio, gusta)
    texto += context.getString(R.string.resumen_linea_etiquetas, etiquetas)
    texto += context.getString(R.string.resumen_linea_comentario, comentario.ifBlank { context.getString(R.string.sin_comentario)})
    texto += context.getString(R.string.resumen_linea_precio, precio, cantidad, subtotal)
    texto += if (descuento) context.getString(R.string.descuento_estudiante, subtotal - precioFinal)
    else context.getString(R.string.descuento_no_aplica)
    texto += context.getString(R.string.precio_final, precioFinal)
    return texto
}

