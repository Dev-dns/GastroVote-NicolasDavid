package com.example.gastrovotedavidns.ui.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.gastrovotedavidns.R

@OptIn(ExperimentalMaterial3Api::class) // Es necesario poner esta linea para evitar el error que nos puede dar
@Composable
fun CabeceraSuperior(titulo: String, onAtras: (() -> Unit)? = null, acciones: @Composable RowScope.() -> Unit = {} ) { // Añadimos la opcion acciones, que se utilizara para pintar el menu
    TopAppBar(
        title = { Text(titulo) },
        navigationIcon = {
            if (onAtras != null) { // Comprobamos si hemos recibido alguna funcion para ir atras, sino no mostramos la flecha porque no haria nada
                IconButton(onClick = onAtras) {
                    Icon(
                        painter = painterResource(R.drawable.arrowback),
                        contentDescription = stringResource(R.string.descripcion_boton_volver)
                    )
                }
            }
        } ,
        actions = acciones, // Le mandamos nuestras acciones al parametro actions de topaapbar
        //Establecemos la paleta de colores
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}