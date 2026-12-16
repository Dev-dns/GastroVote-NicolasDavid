package com.example.gastrovotedavidns.ui.resenia

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.model.TamanioTapa
import com.example.gastrovotedavidns.ui.components.BotonPrincipal
import com.example.gastrovotedavidns.ui.components.EtiquetaCampo
import com.example.gastrovotedavidns.ui.components.TituloSeccion
import kotlin.math.roundToInt


@Composable
fun TuReseniaTamanio(tamanioSelected: TamanioTapa, onTamanioChange : (TamanioTapa) ->Unit) {
    Column(modifier = Modifier.padding(12.dp)) {
        TituloSeccion(stringResource(R.string.titulo_tus_resenias))
        FlowRow {
            Text(
                stringResource(R.string.tamanio), modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .padding(end = 8.dp)
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = tamanioSelected == TamanioTapa.TAPA,
                    onClick = { onTamanioChange(TamanioTapa.TAPA) }
                )
                Text(stringResource(TamanioTapa.TAPA.nombreRes))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = tamanioSelected == TamanioTapa.MEDIA,
                    onClick = { onTamanioChange(TamanioTapa.MEDIA) }
                )
                Text(stringResource(TamanioTapa.MEDIA.nombreRes))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = tamanioSelected == TamanioTapa.RACION,
                    onClick = { onTamanioChange(TamanioTapa.RACION)  }
                )
                Text(stringResource(TamanioTapa.RACION.nombreRes))
            }
        }
    }
}


@Composable
fun TuReseniaPuntuacion(
    estrellaTuResenia: Int,
    textoEstrellas: String,
    onPuntuacionChange: (Int, String) -> Unit
) {
    // Un texto por cada número de estrellas (posición 0 a 5)
    val textos = listOf(
        stringResource(R.string.sin_puntuar),
        stringResource(R.string.mejorable),
        stringResource(R.string.mejorable),
        stringResource(R.string.correcta),
        stringResource(R.string.muy_buena),
        stringResource(R.string.espectacular)
    )

    Column(modifier = Modifier.padding(12.dp)) {
        Text(stringResource(R.string.puntuacion))
        Row {
            repeat(5) { index ->
                Icon(
                    painter = painterResource(
                        if (index + 1 > estrellaTuResenia) R.drawable.star_outline else R.drawable.star
                    ),
                    contentDescription = stringResource(R.string.descripcion_estrella),
                    modifier = Modifier.clickable {
                        onPuntuacionChange(index + 1, textos[index + 1])
                    },
                    tint = MaterialTheme.colorScheme.secondary
                )
            }
            Text(textoEstrellas, modifier = Modifier.padding(start = 10.dp))
        }
    }
}

@Composable
fun TuReseniaCalidadPrecio(calidadPrecio: Float, onCalidadPrecioChange: (Float) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
        EtiquetaCampo(stringResource(R.string.calidad_precio))
        Slider(
            value = calidadPrecio,
            onValueChange = { newValue ->
                onCalidadPrecioChange(newValue)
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
}

//Cada vez que se pulsa o cambia el estado de alguna se pasa el estado de las tres para controlarlo, utilizando únicamente el que tiene que cambiar
@Composable
fun TuReseniaEtiquetas(
    vegetariana: Boolean,
    sinGluten: Boolean,
    picante: Boolean,
    onEtiquetasChange : (Boolean, Boolean, Boolean) -> Unit
) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox( //CheckBox Vegetariana
                checked = vegetariana,
                onCheckedChange = { onEtiquetasChange(it, sinGluten, picante) }
            )
            Text(stringResource(R.string.vegetariana))
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox( // Checkbox SinGluten
                checked = sinGluten,
                onCheckedChange = { onEtiquetasChange(vegetariana, it, picante) }
            )
            Text(stringResource(R.string.sin_gluten))
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox( // Checkbox Picante
                checked = picante,
                onCheckedChange = { onEtiquetasChange(vegetariana, sinGluten, it) }
            )
            Text(stringResource(R.string.picante))
        }
    }
}


@Composable
fun TuReseniaMeGusta(meGusta: Boolean , onGustaChange : (Boolean) -> Unit)  {
    Row(verticalAlignment = Alignment.CenterVertically) {
        EtiquetaCampo(stringResource(R.string.me_gusta))
        Switch(
            checked = meGusta,
            onCheckedChange = { onGustaChange(it) }, modifier = Modifier.padding(12.dp)
        )
        if (meGusta) {
            Text(stringResource(R.string.te_gusta_esta_tapa))
        } else {
            Text(stringResource(R.string.te_ha_gustado))
        }
    }
}

//Misma lógica que en la otra pantalla, simplemente utilizo ese onX
@Composable
fun TuReseniaEstudiante(descuentoEstudiante: Boolean, onEstudianteChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox( // Checkbox Estudiante
            checked = descuentoEstudiante,
            onCheckedChange = { onEstudianteChange(it) },
            modifier = Modifier.padding(12.dp)
        )
        Text(stringResource(R.string.etiqueta_descuento_estudiante))
    }
}

//Misma lógica, simplemente como en el resto usamos la función onX para replicar como el remember de compose para que siempre se realicen los cambios
@Composable
fun TuReseniaComentario(comentarioResenia: String, maxCaracteres: Int, onComentarioChange : (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp)
    ) {
        OutlinedTextField(
            value = comentarioResenia,
            onValueChange = { nuevoTexto ->
                if (nuevoTexto.length <= maxCaracteres) {
                    onComentarioChange(nuevoTexto)
                }
            },
            label = { Text(stringResource(R.string.etiqueta_comentario)) },
            placeholder = { Text(stringResource(R.string.texto_opinion_tapa)) },
            modifier = Modifier.fillMaxWidth()

        )

        Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
            Text("${comentarioResenia.length}/${maxCaracteres}", textAlign = TextAlign.End)
        }

    }
}


//Como he quitado la lógica de este archivo, lo que harán ahora los botones es mostrar lo visual y a la ahora de realizar las acciones llamarán las funciones que les paso con la lógica
@Composable
fun TuReseniaBotones(onLimpiar: () -> Unit, onPublicar: () -> Unit) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp).height(IntrinsicSize.Min)
    ) {
        Button(onClick = onLimpiar, modifier = Modifier.weight(1f).fillMaxHeight()) {
            Text(stringResource(R.string.boton_limpiar))
        }
        BotonPrincipal(
            stringResource(R.string.boton_publicar_resenia),
            onClick = onPublicar,
            modifier = Modifier.weight(1f).fillMaxHeight()
        )
    }
}




