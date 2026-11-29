package com.example.gastrovotedavidns.ui.resenia

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.gastrovotedavidns.R

//Extraigo la lógica de ambos diálogos para poder controlarlos desde aquí, reciben lo que tienen que hacer por funciones
@Composable
fun DialogoLimpiar(onConfirmar: () -> Unit, onCancelar: () -> Unit) {
    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text(stringResource(R.string.limpiar_la_rese_a)) },
        text = { Text(stringResource(R.string.est_s_seguro_de_que_quieres_borrar_todos_los_datos_de_la_rese_a_esta_acci_n_no_se_puede_deshacer)) },
        confirmButton = { Button(onClick = onConfirmar) { Text(stringResource(R.string.s_limpiar)) } },
        dismissButton = { Button(onClick = onCancelar) { Text(stringResource(R.string.cancelar)) } }
    )
}

@Composable
fun DialogoLogro(onCerrar: () -> Unit) {
    AlertDialog(
        onDismissRequest = onCerrar,
        title = { Text(stringResource(R.string.cr_tico_gastron_mico)) },
        text = { Text(stringResource(R.string.dialogo_logro_gastronomico)) },
        confirmButton = { Button(onClick = onCerrar) { Text(stringResource(R.string.viva_murcia)) } }
    )
}

@Composable
fun DialogoDescarte(onDescartar: () -> Unit, onSeguir: () -> Unit) {
    AlertDialog(
        onDismissRequest = onSeguir,
        title = { Text(stringResource(R.string.descartar_resenia_titulo)) },
        text = { Text(stringResource(R.string.descartar_resenia_texto)) },
        confirmButton = { Button(onClick = onDescartar) { Text(stringResource(R.string.descartar)) } },
        dismissButton = { Button(onClick = onSeguir) { Text(stringResource(R.string.seguir_editando)) } }
    )
}

@Composable
fun DialogoAcercaDe(onCerrar: () -> Unit) {
    AlertDialog(
        onDismissRequest = onCerrar,
        title = { Text(stringResource(R.string.acerca_de_gastrovote)) },
        text = { Text(stringResource(R.string.nombre_de_la_app_gastrovote_version_0_2_0_nombre_del_autor_david_nicol_s_s_nchez)) },
        confirmButton = { Button(onClick = onCerrar) { Text(stringResource(R.string.viva_murcia)) } }
    )
}