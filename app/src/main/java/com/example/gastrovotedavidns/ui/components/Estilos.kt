package com.example.gastrovotedavidns.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

//Estilos reutilizables para usar en la aplicacion y no repetir codigo
@Composable
fun TituloSeccion(texto: String, modifier: Modifier = Modifier) {
    Text(texto, color = MaterialTheme.colorScheme.tertiary,
        style = MaterialTheme.typography.titleSmall,
        modifier = modifier.padding(start = 12.dp))
}

@Composable
fun EtiquetaCampo(texto: String, modifier: Modifier = Modifier) {
    Text(texto, style = MaterialTheme.typography.bodyLarge, modifier = modifier.padding(12.dp))
}

@Composable
fun BotonPrincipal(texto: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(onClick = onClick, modifier = modifier,
        colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.secondary)) {
        Text(texto, textAlign = TextAlign.Center)
    }
}

@Composable
fun BotonSecundario(texto: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(onClick = onClick, modifier = modifier,
        colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.primary)) {
        Text(texto, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.secondary)
    }
}