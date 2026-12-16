package com.example.gastrovotedavidns.ui.resenia

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.model.obtenerTextoLogros

//Extraigo la lógica de ambos diálogos para poder controlarlos desde aquí, reciben lo que tienen que hacer por funciones
@Composable
fun DialogoLimpiar(onConfirmar: () -> Unit, onCancelar: () -> Unit) {
    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text(stringResource(R.string.dialogo_limpiar_titulo)) },
        text = { Text(stringResource(R.string.dialogo_limpiar_texto)) },
        confirmButton = { Button(onClick = onConfirmar) { Text(stringResource(R.string.dialogo_limpiar_confirmar)) } },
        dismissButton = { Button(onClick = onCancelar) { Text(stringResource(R.string.cancelar)) } }
    )
}

@Composable
fun DialogoLogro(logros : List<Int>, onCerrar: () -> Unit) {
    AlertDialog(
        onDismissRequest = onCerrar,
        title = { Text(stringResource(R.string.dialogo_logro_titulo)) },
        text = {
            Column { // Es la unica manera de que dentro del dialogo, podamos obtener los recursos de los logros y aplicarlos
                logros.forEach { logro ->
                    val (titulo, descripcion) = obtenerTextoLogros(logro)
                    Text(stringResource(titulo), fontWeight = FontWeight.Bold)
                    Text(stringResource(descripcion))
                }
            }
        },
        confirmButton = { Button(onClick = onCerrar) { Text(stringResource(R.string.dialogo_logro_boton)) } }
    )
}

@Composable
fun DialogoDescarte(onDescartar: () -> Unit, onSeguir: () -> Unit) {
    AlertDialog(
        onDismissRequest = onSeguir,
        title = { Text(stringResource(R.string.dialogo_descartar_titulo)) },
        text = { Text(stringResource(R.string.dialogo_descartar_texto)) },
        confirmButton = { Button(onClick = onDescartar) { Text(stringResource(R.string.dialogo_descartar_confirmar)) } },
        dismissButton = { Button(onClick = onSeguir) { Text(stringResource(R.string.dialogo_descartar_seguir)) } }
    )
}

@Composable
fun DialogoAcercaDe(onCerrar: () -> Unit) {
    AlertDialog(
        onDismissRequest = onCerrar,
        title = { Text(stringResource(R.string.dialogo_acerca_de_titulo)) },
        text = { Text(stringResource(R.string.dialogo_acerca_de_texto)) },
        confirmButton = { Button(onClick = onCerrar) { Text(stringResource(R.string.dialogo_logro_boton)) } }
    )
}