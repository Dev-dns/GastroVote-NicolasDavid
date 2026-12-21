package com.example.gastrovotedavidns.ui.misresenias

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.ui.components.TarjetaResenia

@Composable
fun PantallaMisResenias(modifier : Modifier, viewModel: MisReseniasViewModel = viewModel()){

    val resenias by viewModel.misResenias.collectAsState()
    val bares by viewModel.bares.collectAsState()

    val nombresBares = remember(bares) { bares.associate { it.id to it.nombre } }

    if (resenias.isEmpty()) {
        Text(
            text = stringResource(R.string.sin_resenias),
            modifier = modifier.padding(16.dp)
        )
    } else {
        LazyColumn(
            modifier = modifier,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(resenias, key = { it.id }) { resenia ->
                TarjetaResenia(
                    resenia = resenia,
                    nombreBar = nombresBares[resenia.barId] ?: ""
                )
            }
        }
    }
}
