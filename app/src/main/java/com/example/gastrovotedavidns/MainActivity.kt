package com.example.gastrovotedavidns

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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

@Composable
fun PantallaResenia(modifier: Modifier){

    val scrollState = rememberScrollState()
    val listaBares: Array<String> = stringArrayResource(R.array.lista_bares)
    val listaTapas: Array<String> = stringArrayResource(R.array.lista_tapas)
    val descripcionesTapas: Array<String> = stringArrayResource(R.array.descripciones_tapas)
    val preciosTapas: Array<String> = stringArrayResource(R.array.precios_tapas)

    var estrellasTapas : IntArray = intArrayOf(3, 4, 5, 3, 4, 2, 1, 5)
    var gustaTapas = remember { mutableStateListOf(false,true,false,false,true,true,false,true) }

    var tamanioSelected by remember { mutableStateOf("media") }

    var posicionBar by remember { mutableIntStateOf(0) }
    var numeroTotalBares = listaBares.size

    var textoEstrellas by remember { mutableStateOf("") }
    var estrellaTuResenia by remember { mutableIntStateOf(0) }

    var calidadPrecio by remember { mutableFloatStateOf(5f) }

    var vegetariana by remember { mutableStateOf(false) }
    var sinGluten by remember { mutableStateOf(false) }
    var picante by remember { mutableStateOf(false) }

    var meGusta by remember { mutableStateOf(false) }

    var descuentoEstudiante by remember { mutableStateOf(false) }

    var comentarioResenia by remember {mutableStateOf("")}
    var maxCaracteres = 200

    var mostrarDialogoLimpiar by remember { mutableStateOf(false) }


    Column(modifier = modifier
        .verticalScroll(scrollState)
        .background(MaterialTheme.colorScheme.background)) {
        //Imagen del banner de Gastrovote
        Image(
            painter = painterResource(R.drawable.banner_gastrovote_resenia),
            contentDescription = stringResource(R.string.banner_actividad_rese_a)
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
                        posicionBar--;
                    }else{
                        posicionBar = numeroTotalBares-1;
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
                        posicionBar++;
                    }else{
                        posicionBar = 0;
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
                        },
                        tint = MaterialTheme.colorScheme.secondary
                    )
                    

                }
                Text(descripcionesTapas[posicionBar], style = MaterialTheme.typography.bodySmall)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(preciosTapas[posicionBar], style = MaterialTheme.typography.bodyMedium)
                    Row(modifier = Modifier.padding(start = 20.dp)) {
                        for(i in 1..estrellasTapas[posicionBar]){
                            Icon(
                                painter = painterResource(id = R.drawable.star),
                                contentDescription = stringResource(R.string.estrella_completa),
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                        for(i in estrellasTapas[posicionBar]..4){
                            Icon(
                                painter = painterResource(id = R.drawable.star_outline),
                                contentDescription = stringResource(R.string.estrella_solo_bordes),
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }
        }


        //Seccion Tu Reseña
        Column(modifier = Modifier.padding(12.dp)) {
            Text(stringResource(R.string.tu_rese_a),color = MaterialTheme.colorScheme.tertiary,style = MaterialTheme.typography.titleSmall,modifier = Modifier.padding(start = 12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(R.string.tama_o))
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
            Row() {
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
                valueRange = 1f..10f,
                steps = 8,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "${calidadPrecio.roundToInt()}/10",
                modifier = Modifier.padding(12.dp)
            )
        }

        //Seccion Tipos / Vegetariana / Sin gluten / picante
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(12.dp)) {
            Checkbox( //CheckBox Picante
                checked = vegetariana,
                onCheckedChange = { vegetariana = !vegetariana }
            )
            Text(stringResource(R.string.vegetariana))
            Checkbox( // Checkbox SinGluten
                checked = sinGluten,
                onCheckedChange = { sinGluten = !sinGluten }
            )
            Text(stringResource(R.string.sin_gluten))
            Checkbox( // Checkbox Picante
                checked = picante,
                onCheckedChange = { picante = !picante }
            )
            Text(stringResource(R.string.picante))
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
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp)) {
            Button( // Boton de limpiar
                onClick = {
                    mostrarDialogoLimpiar = true
                },
                modifier = Modifier.weight(1f)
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
                                tamanioSelected = "media"
                                textoEstrellas = ""
                                estrellaTuResenia = 0
                                calidadPrecio = 5f
                                vegetariana = false
                                sinGluten = false
                                picante = false
                                meGusta = false
                                descuentoEstudiante = false
                                comentarioResenia = ""
                                mostrarDialogoLimpiar = false
                            }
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


            Spacer(modifier = Modifier.weight(0.1f))
            Button( // Boton de publicar reseña
                onClick = {  },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.secondary)
            ) {
                Text(stringResource(R.string.publicar_rese_a))
            }
        }
        

    }
}