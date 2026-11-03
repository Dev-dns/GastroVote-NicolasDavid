package com.example.gastrovotedavidns

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme
import kotlin.math.roundToInt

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

@SuppressLint("LocalContextGetResourceValueCall") // He tenido que poner esta linea porque sino me daba un error al utilizar context para coger recursos de strings
@Composable
fun PantallaResenia(modifier: Modifier){

    val scrollState = rememberScrollState()
    val listaBares: Array<String> = stringArrayResource(R.array.lista_bares)
    val listaTapas: Array<String> = stringArrayResource(R.array.lista_tapas)
    val descripcionesTapas: Array<String> = stringArrayResource(R.array.descripciones_tapas)
    val preciosTapas: Array<String> = stringArrayResource(R.array.precios_tapas)

    val estrellasTapas : IntArray = intArrayOf(3, 4, 5, 3, 4, 2, 1, 5)
    val gustaTapas = remember { mutableStateListOf(false,true,false,false,true,true,false,true) }

    var tamanioSelected by remember { mutableStateOf("tapa") }

    var posicionBar by remember { mutableIntStateOf(0) }
    val numeroTotalBares = listaBares.size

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

    val barReseniado = remember { mutableStateListOf(false,false,false,false,false,false,false,false) }

    var mostrarLogroGastronomico by remember { mutableStateOf(false) }
    var logroMostrado by remember { mutableStateOf(false) }

    //LinearProgressIndicator para indicar cuantos bares llevamos reseñados
    val reseniados = barReseniado.count{ it }


    Column(modifier = modifier
        .verticalScroll(scrollState)
        .background(MaterialTheme.colorScheme.background)) {
        //Imagen del banner de Gastrovote
        Image(
            painter = painterResource(R.drawable.banner_gastrovote_resenia),
            contentDescription = stringResource(R.string.banner_actividad_rese_a),
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )
        //Titulo principal
        Text(text= stringResource(R.string.gastrovote),style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(start = 14.dp, top = 10.dp))
        //Subtitulo
        Text(text= stringResource(R.string.ruta_de_la_tapa), color = MaterialTheme.colorScheme.secondary, style = MaterialTheme.typography.titleMedium,modifier = Modifier.padding(12.dp))

        //Seccion elige el bar
        Text(text= stringResource(R.string.elige_el_bar), color = MaterialTheme.colorScheme.tertiary,style = MaterialTheme.typography.titleSmall,modifier = Modifier.padding(start = 12.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Button(
                onClick = {
                    if(posicionBar-1 >= 0){
                        posicionBar--
                    }else{
                        posicionBar = numeroTotalBares-1
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text(stringResource(R.string.menor_que))
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(listaBares[posicionBar],style = MaterialTheme.typography.titleSmall)
                Text(stringResource(R.string.bar) + (posicionBar+1) + stringResource(R.string.de_8))
            }
            Button(
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.secondary),
                onClick = {
                    if(posicionBar+1 < numeroTotalBares){
                        posicionBar++
                    }else{
                        posicionBar = 0
                    }
                }
            ) {
                Text(stringResource(R.string.mayor_que))
            }
        }

        //Seccion Ficha del bar elegido
        Card(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
            border = BorderStroke(2.dp, MaterialTheme.colorScheme.secondary)

        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(listaTapas[posicionBar], style = MaterialTheme.typography.titleMedium)



                    Icon(
                        painter = if (gustaTapas[posicionBar]) painterResource(id = R.drawable.heart) else painterResource(id = R.drawable.heart_outline),
                        contentDescription = stringResource(R.string.corazon_de_me_gusta),
                        modifier = Modifier.clickable {
                            gustaTapas[posicionBar] = !gustaTapas[posicionBar] // Cambia el estado al hacer clic
                            //Sacamos un toast al pulsar el corazon de me gusta para indicar que se ha marcado o desmarcado
                            if(gustaTapas[posicionBar]){
                                Toast.makeText(context,
                                    R.string.a_adido_a_favoritos,Toast.LENGTH_SHORT).show()
                            }else{
                                Toast.makeText(context,
                                    R.string.quitado_de_favoritos,Toast.LENGTH_SHORT).show()
                            }
                        },
                        tint = MaterialTheme.colorScheme.secondary
                    )



                }
                Text(descripcionesTapas[posicionBar], style = MaterialTheme.typography.bodySmall)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("${preciosTapas[posicionBar]}€", style = MaterialTheme.typography.bodyMedium)
                    Row(modifier = Modifier.padding(start = 20.dp)) {
                        repeat(5) {index ->
                            Icon(
                                painter = if (index >= estrellasTapas[posicionBar]) painterResource(id = R.drawable.star_outline) else painterResource(id = R.drawable.star),
                                contentDescription = stringResource(R.string.estrella_de_rese_a),
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }
        }


        //Seccion Tu Reseña
        Column (modifier = Modifier.padding(12.dp)) {
            Text(stringResource(R.string.tu_rese_a),color = MaterialTheme.colorScheme.tertiary,style = MaterialTheme.typography.titleSmall,modifier = Modifier.padding(start = 12.dp))
            FlowRow{
                    Text(stringResource(R.string.tama_o),modifier = Modifier
                        .align(Alignment.CenterVertically)
                        .padding(end = 8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = tamanioSelected == "tapa",
                            onClick = { tamanioSelected = "tapa" }
                        )
                        Text(stringResource(R.string.tapa))
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = tamanioSelected == "media",
                            onClick = { tamanioSelected = "media" }
                        )
                        Text(stringResource(R.string.media))
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = tamanioSelected == "racion",
                            onClick = { tamanioSelected = "racion" }
                        )
                        Text(stringResource(R.string.raci_n))
                    }
            }
        }


        //Seccion de puntuacion
        Column(modifier = Modifier.padding(12.dp)) {
            Text(stringResource(R.string.puntuacion))
            Row {
                repeat(5) {index ->
                    Icon(
                        painter = if ((index+1) > estrellaTuResenia) painterResource(id = R.drawable.star_outline) else painterResource(id = R.drawable.star),
                        contentDescription = stringResource(R.string.estrella_de_rese_a),
                        modifier = Modifier.clickable {
                            estrellaTuResenia = index+1
                        },
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
                when (estrellaTuResenia) {
                    0 -> textoEstrellas = stringResource(R.string.sin_puntuar)
                    1 -> textoEstrellas = stringResource(R.string.mejorable)
                    2 -> textoEstrellas = stringResource(R.string.mejorable)
                    3 -> textoEstrellas = stringResource(R.string.correcta)
                    4 -> textoEstrellas = stringResource(R.string.muy_buena)
                    5 -> textoEstrellas = stringResource(R.string.espectacular)


                }
                Text(textoEstrellas, modifier = Modifier.padding(start = 10.dp))
            }

        }

        //Seccion Calidad-Precio
        Row(modifier = Modifier
            .fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(R.string.calidad_precio),modifier = Modifier.padding(12.dp))
            Slider(
                value = calidadPrecio,
                onValueChange = { newValue ->
                    calidadPrecio = newValue
                },
                valueRange = 0f..10f,
                steps = 9,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "${calidadPrecio.roundToInt()}/10",
                modifier = Modifier.padding(12.dp)
            )
        }

        //Seccion Tipos / Vegetariana / Sin gluten / picante
        //Cambio el Row por un FlowRow para que se adapte de manera correcta y se baje abajo cuando sea necesario
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox( //CheckBox Vegetariana
                    checked = vegetariana,
                    onCheckedChange = { vegetariana = !vegetariana }
                )
                Text(stringResource(R.string.vegetariana))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox( // Checkbox SinGluten
                    checked = sinGluten,
                    onCheckedChange = { sinGluten = !sinGluten }
                )
                Text(stringResource(R.string.sin_gluten))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox( // Checkbox Picante
                    checked = picante,
                    onCheckedChange = { picante = !picante }
                )
                Text(stringResource(R.string.picante))
            }
        }

        //Seccion Me gusta
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(R.string.me_gusta),modifier = Modifier.padding(12.dp))
            Switch(
                checked = meGusta,
                onCheckedChange = { meGusta = !meGusta },modifier = Modifier.padding(12.dp)
            )
            if(meGusta){
                Text(stringResource(R.string.te_gusta_esta_tapa))
            }else{
                Text(stringResource(R.string.te_ha_gustado))
            }
        }


        //Seccion Descuento Estudiante
        Row(verticalAlignment = Alignment.CenterVertically ) {
            Checkbox( // Checkbox Estudiante
                checked = descuentoEstudiante,
                onCheckedChange = { descuentoEstudiante = !descuentoEstudiante },
                modifier = Modifier.padding(12.dp)
            )
            Text(stringResource(R.string.descuento_estudiante_10))
        }

        //Seccion Comentario (Opcional)
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp)) {
            OutlinedTextField(
                value = comentarioResenia,
                onValueChange = { nuevoTexto ->
                    if(nuevoTexto.length <= maxCaracteres){
                        comentarioResenia = nuevoTexto
                    }
                },
                label = {Text(stringResource(R.string.comentario_opcional))},
                placeholder = {Text(stringResource(R.string.este_tapa_me_parece))},
                modifier = Modifier.fillMaxWidth()

            )

            Row(horizontalArrangement = Arrangement.End,modifier = Modifier.fillMaxWidth()) {
                Text("${comentarioResenia.length}/${maxCaracteres}",textAlign = TextAlign.End)
            }

        }

        //Seccion de los botones
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp),modifier = Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp)
            .height(IntrinsicSize.Min)) { // Utilizamos el size para que coja la del hijo mas grande
            Button( // Boton de limpiar
                onClick = {
                    mostrarDialogoLimpiar = true
                },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight() // Le permitimos que coja el height hasta coger al IntrinsicSize
            ) {
                Text(stringResource(R.string.limpiar))
            }
            //Codigo para el dialogo de confirmacion de limpieza de los datos
            if (mostrarDialogoLimpiar) {
                AlertDialog(
                    onDismissRequest = {
                        //Si el usuario clicka fuera del dialogo salimos
                        mostrarDialogoLimpiar = false
                    },
                    //Titulo de la ventana
                    title = { Text(text = stringResource(R.string.limpiar_la_rese_a)) },
                    text = { Text(text = stringResource(R.string.est_s_seguro_de_que_quieres_borrar_todos_los_datos_de_la_rese_a_esta_acci_n_no_se_puede_deshacer)) },
                    confirmButton = {
                        Button(
                            onClick = {
                                //Proceso de limpiar todas las variables
                                tamanioSelected = "tapa"
                                textoEstrellas = ""
                                estrellaTuResenia = 0
                                calidadPrecio = 5f
                                vegetariana = false
                                sinGluten = false
                                picante = false
                                meGusta = false
                                descuentoEstudiante = false
                                comentarioResenia = ""
                                resumen = ""
                                mostrarDialogoLimpiar = false
                                Toast.makeText(context,
                                    R.string.formulario_limpio,Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(stringResource(R.string.s_limpiar))
                        }
                    },
                    dismissButton = {
                        Button(
                            onClick = {
                                mostrarDialogoLimpiar = false
                            }
                        ) {
                            Text(stringResource(R.string.cancelar))
                        }
                    }
                )
            }



            Button( // Boton de publicar reseña
                onClick = {
                    if(estrellaTuResenia == 0){
                        Toast.makeText(context,
                            R.string.punt_a_la_tapa_antes_de_publicar,Toast.LENGTH_SHORT).show()
                    }else{
                        barReseniado[posicionBar] = true
                        var textoTamanio = ""
                        resumen = ""
                        var cantidad = 0.0
                        when(tamanioSelected){
                            "media" -> {
                                textoTamanio = context.getString(R.string.media_raci_n)
                                cantidad = 2.0
                            }
                            "tapa" -> {
                                textoTamanio = context.getString(R.string.tapa_mayus)
                                cantidad = 1.0
                            }
                            "racion" -> {
                                textoTamanio = context.getString(R.string.raci_n_mayus)
                                cantidad = 3.0
                            }
                        }
                        val gusta: String = if(meGusta){
                            context.getString(R.string.si)
                        }else{
                            context.getString(R.string.no)
                        }
                        //Cogemos las etiquetas como Picante etc, asi como el comentario
                        val etiquetas = listOfNotNull(
                            if (vegetariana) context.getString(R.string.vegetariana) else null,
                            if (sinGluten) context.getString(R.string.sin_gluten) else null,
                            if (picante) context.getString(R.string.picante) else null
                        ).joinToString(", ").ifEmpty { context.getString(R.string.ninguna) }

                        val precio = preciosTapas[posicionBar].toDoubleOrNull() ?: 0.0

                        //He pasado todos los strings al strings.xml para poder traducirlos sin problema y que se vea bien en todos los idiomas
                        resumen += context.getString(R.string.resumen_linea_tapa_bar, listaTapas[posicionBar], listaBares[posicionBar])
                        resumen += context.getString(R.string.resumen_linea_tamanio, textoTamanio, estrellaTuResenia, textoEstrellas)
                        resumen += context.getString(R.string.resumen_linea_calidad_gusta, calidadPrecio, gusta)
                        resumen += context.getString(R.string.resumen_linea_etiquetas, etiquetas)
                        resumen += context.getString(R.string.resumen_linea_comentario, comentarioResenia.ifBlank { "-" })
                        resumen += context.getString(R.string.resumen_linea_precio, precio, cantidad, (cantidad * precio))

                        if (descuentoEstudiante) {
                            resumen += context.getString(R.string.descuento_estudiante, (cantidad * precio) * 0.10)
                            resumen += context.getString(R.string.precio_final, (cantidad * precio) - ((cantidad * precio) * 0.10))
                        } else {
                            resumen += context.getString(R.string.descuento_no_aplica)
                            resumen += context.getString(R.string.precio_final, (cantidad * precio))
                        }




                        Toast.makeText(context,
                            context.getString(R.string.rese_a_publicada),Toast.LENGTH_SHORT).show()


                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.secondary)
            ) {
                Text(stringResource(R.string.publicar_rese_a),textAlign = TextAlign.Center)
            }


        }

        //Seccion Resumen
        Row(horizontalArrangement = Arrangement.Center) {
            Text(resumen, modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .background(MaterialTheme.colorScheme.secondary))
        }



        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(R.string.ruta_de_bares, reseniados, numeroTotalBares), modifier = Modifier.padding(10.dp))
            LinearProgressIndicator(
                progress = {reseniados.toFloat() / numeroTotalBares.toFloat()},
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.secondary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
        }

        //Logro Crítico Gastronomico
        if(reseniados >= 3 && !logroMostrado){
            mostrarLogroGastronomico = true
        }

        if (mostrarLogroGastronomico) {
            AlertDialog(
                onDismissRequest = {
                    //Si el usuario clicka fuera del dialogo salimos
                    mostrarLogroGastronomico = false
                    logroMostrado = true
                },
                //Titulo de la ventana
                title = { Text(stringResource(R.string.cr_tico_gastron_mico)) },
                text = { Text(stringResource(R.string.has_realizado_una_rese_a_de_3_bares_distintos_y_has_obtenido_el_t_tulo_de_cr_tico_gastron_mico_tu_paladar_es_digno_de_una_estrella_michelin)) },
                confirmButton = {
                    Button(
                        onClick = {
                            mostrarLogroGastronomico = false
                            logroMostrado = true
                        }
                    ) {
                        Text(stringResource(R.string.viva_murcia))
                    }
                },
            )
        }



    }
}