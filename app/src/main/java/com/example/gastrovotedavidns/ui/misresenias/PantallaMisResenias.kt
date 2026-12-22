package com.example.gastrovotedavidns.ui.misresenias

import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gastrovotedavidns.EXTRA_ID_BAR
import com.example.gastrovotedavidns.EXTRA_ID_RESENIA
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.data.database.entidades.Resenia
import com.example.gastrovotedavidns.ui.components.TarjetaResenia
import com.example.gastrovotedavidns.ui.resenia.ResenaActivity
import com.example.gastrovotedavidns.ui.ruta.RutaActivity

@Composable
fun PantallaMisResenias(modifier : Modifier, viewModel: MisReseniasViewModel = viewModel()){

    val resenias by viewModel.misResenias.collectAsState()
    val bares by viewModel.bares.collectAsState()
    val barSeleccionado by viewModel.barSeleccionado.collectAsState()
    val context = LocalContext.current

    val nombresBares = remember(bares) { bares.associate { it.id to it.nombre } }

    var reseniaABorrar by remember { mutableStateOf<Resenia?>(null) }

    Column(modifier = modifier) {
        FiltroBares(
            bares = bares,
            barSeleccionado = barSeleccionado,
            onSeleccionar = { viewModel.seleccionarBar(it) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp)
        )

        if (resenias.isEmpty()) {
            Text(
                text = stringResource(
                    if (barSeleccionado == null) R.string.sin_resenias else R.string.sin_resenias_bar
                ),
                modifier = Modifier.padding(16.dp)
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(resenias, key = { it.id }) { resenia ->
                    var menuAbierto by remember { mutableStateOf(false) }

                    Box {
                        TarjetaResenia(
                            resenia = resenia,
                            nombreBar = nombresBares[resenia.barId] ?: "",
                            modifier = Modifier.combinedClickable(
                                onClick = { },
                                onLongClick = { menuAbierto = true }
                            )
                        )

                        DropdownMenu(
                            expanded = menuAbierto,
                            onDismissRequest = { menuAbierto = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.menu_editar)) },
                                onClick = {
                                    menuAbierto = false
                                    val intent = Intent(context, ResenaActivity::class.java)
                                    intent.putExtra(EXTRA_ID_BAR, resenia.barId)
                                    intent.putExtra(EXTRA_ID_RESENIA, resenia.id)
                                    context.startActivity(intent)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.menu_borrar)) },
                                onClick = {
                                    menuAbierto = false
                                    reseniaABorrar = resenia
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    val resenia = reseniaABorrar
    if (resenia != null) {
        DialogoBorrarResenia(
            onConfirmar = {
                viewModel.borrarResenia(resenia)
                reseniaABorrar = null
                Toast.makeText(context, R.string.toast_resenia_borrada, Toast.LENGTH_SHORT).show()
            },
            onCancelar = { reseniaABorrar = null }
        )
    }
}

@Composable
private fun DialogoBorrarResenia(onConfirmar: () -> Unit, onCancelar: () -> Unit) {
    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text(stringResource(R.string.dialogo_borrar_resenia_titulo)) },
        text = { Text(stringResource(R.string.dialogo_borrar_resenia_texto)) },
        confirmButton = {
            Button(onClick = onConfirmar) { Text(stringResource(R.string.menu_borrar)) }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) { Text(stringResource(R.string.cancelar)) }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class) // Como ExposedDropdownMenuBox esta en prueba, hay que poner esto
@Composable
private fun FiltroBares(
    bares: List<Bar>,
    barSeleccionado: Int?,
    onSeleccionar: (Int?) -> Unit,
    modifier: Modifier = Modifier
) {
    var desplegado by rememberSaveable { mutableStateOf(false) }

    val todos = stringResource(R.string.todos_los_bares)
    val textoSeleccionado = bares.firstOrNull { it.id == barSeleccionado }?.nombre ?: todos

    ExposedDropdownMenuBox(
        expanded = desplegado,
        onExpandedChange = { desplegado = it },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = textoSeleccionado,
            onValueChange = {},
            readOnly = true,
            label = { Text(stringResource(R.string.filtrar_por_bar)) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = desplegado) },
            modifier = Modifier
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = desplegado,
            onDismissRequest = { desplegado = false }
        ) {
            DropdownMenuItem(
                text = { Text(todos) },
                onClick = {
                    onSeleccionar(null)
                    desplegado = false
                }
            )
            bares.forEach { bar ->
                DropdownMenuItem(
                    text = { Text(bar.nombre) },
                    onClick = {
                        onSeleccionar(bar.id)
                        desplegado = false
                    }
                )
            }
        }
    }
}
