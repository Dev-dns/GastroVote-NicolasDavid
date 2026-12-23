package com.example.gastrovotedavidns.ui.ajustes

import android.Manifest
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.PreferenciasApp
import com.example.gastrovotedavidns.notificaciones.tienePermisoNotificaciones
import com.example.gastrovotedavidns.ui.components.CabeceraSuperior
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme
import com.example.gastrovotedavidns.worker.probarRecordatorio

class AjustesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            GastroVoteDavidNSTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CabeceraSuperior(
                            titulo = stringResource(R.string.ajustes),
                            onAtras = { onBackPressedDispatcher.onBackPressed() }
                        )
                    }) { innerPadding ->
                    PantallaAjustes(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }


}

@Composable
fun PantallaAjustes(modifier : Modifier){

    val context = LocalContext.current
    val prefs = remember { PreferenciasApp(context) }

    var nombre by remember { mutableStateOf(prefs.getNombre()) }

    var notificaciones by remember { // Iniciamos las notificaciones comprobando el estado del permiso
        mutableStateOf(prefs.notificacionesActivas() && tienePermisoNotificaciones(context))
    }
    //Usamos este lanzador para recibir el resultado de si el usuario nos concede el permiso para activar las notificaciones
    val lanzadorPermiso = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        notificaciones = concedido
        prefs.guardarNotificaciones(concedido)
        if (!concedido) {
            Toast.makeText(context, R.string.toast_sin_permiso_notificaciones, Toast.LENGTH_SHORT).show()
        }
    }



    Column(modifier = modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        OutlinedTextField(
            value = nombre,
            onValueChange = { nuevoTexto ->
                nombre = nuevoTexto
                prefs.guardarNombre(nuevoTexto.trim())
            },
            label = { Text(stringResource(R.string.etiqueta_nombre)) },
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(R.string.etiqueta_notificaciones), modifier = Modifier.weight(1f))
            Switch(
                checked = notificaciones,
                onCheckedChange = { activas ->
                   if(activas && !tienePermisoNotificaciones(context)){ // Si quiere activar y no tenemos todavía el permiso, lo pide
                       lanzadorPermiso.launch(Manifest.permission.POST_NOTIFICATIONS)

                   }else{ // Si quiere activar o desactivar pero ya tenemos el permiso, lo hace de manera automática
                       notificaciones = activas
                       prefs.guardarNotificaciones(activas)
                   }
                }
            )
        }

        Button(
            onClick = {
                probarRecordatorio(context)
                Toast.makeText(context, R.string.toast_recordatorio_lanzado, Toast.LENGTH_SHORT).show()
            },
            enabled = notificaciones,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.probar_recordatorio))
        }
    }


}