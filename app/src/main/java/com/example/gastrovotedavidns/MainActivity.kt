package com.example.gastrovotedavidns

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gastrovotedavidns.data.PreferenciasApp
import com.example.gastrovotedavidns.model.TipoConectividad
import com.example.gastrovotedavidns.notificaciones.crearCanalNotificaciones
import com.example.gastrovotedavidns.red.conexionDispositivo
import com.example.gastrovotedavidns.ui.ajustes.AjustesActivity
import com.example.gastrovotedavidns.ui.bienvenida.BienvenidaActivity
import com.example.gastrovotedavidns.ui.components.BotonPrincipal
import com.example.gastrovotedavidns.ui.components.CabeceraSuperior
import com.example.gastrovotedavidns.ui.components.EstadoConexion
import com.example.gastrovotedavidns.ui.components.TituloSeccion
import com.example.gastrovotedavidns.ui.components.compartirGastroVote
import com.example.gastrovotedavidns.ui.favoritos.FavoritosActivity
import com.example.gastrovotedavidns.ui.logros.LogrosActivity
import com.example.gastrovotedavidns.ui.misresenias.MisReseniasActivity
import com.example.gastrovotedavidns.ui.resenia.BarraProgreso
import com.example.gastrovotedavidns.ui.resenia.Cabecera
import com.example.gastrovotedavidns.ui.resenia.DialogoAcercaDe
import com.example.gastrovotedavidns.ui.ruta.RutaActivity
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme
import com.example.gastrovotedavidns.worker.programarRecordatorio

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        //Si no se ha lanzado la bienvenida para introducir el nombre, la lanzamos
        if (!PreferenciasApp(this).bienvenidaVista()) {
            startActivity(Intent(this, BienvenidaActivity::class.java))
        }

        //Creamos el canal de notificaciones nada mas empezar la aplicación
        crearCanalNotificaciones(this)
         //Lanzamos el worker
        programarRecordatorio(this)

        setContent {
            GastroVoteDavidNSTheme {
                var menuAbierto by rememberSaveable { mutableStateOf(false) } // Tenemos que saber si el menu esta abierto
                var acercaDe by rememberSaveable { mutableStateOf(false) }

                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = { // Establecemos la Cabecera superior, le pasamos el título y la acción a realizar
                        CabeceraSuperior(
                            titulo = stringResource(R.string.gastrovote),
                            onAtras = null,
                            acciones = {
                                IconButton(onClick = { menuAbierto = true }) {
                                    Icon(
                                        painter = painterResource(R.drawable.menu_2),
                                        contentDescription = stringResource(R.string.descripcion_menu)
                                    )
                                }
                                DropdownMenu(
                                    expanded = menuAbierto,
                                    onDismissRequest = { menuAbierto = false }   // tocar fuera lo cierra
                                ) {
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.ajustes)) },
                                        onClick = {
                                            menuAbierto = false
                                            startActivity(Intent(this@MainActivity, AjustesActivity::class.java))
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.titulo_favoritos)) },
                                        onClick = {
                                            menuAbierto = false
                                            startActivity(Intent(this@MainActivity,
                                                FavoritosActivity::class.java))
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.mis_logros)) },
                                        onClick = {
                                            menuAbierto = false
                                            startActivity(Intent(this@MainActivity,
                                                LogrosActivity::class.java))
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.mis_resenias)) },
                                        onClick = {
                                            menuAbierto = false
                                            startActivity(Intent(this@MainActivity,
                                                MisReseniasActivity::class.java))
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.menu_acerca_de)) },
                                        onClick = {
                                            menuAbierto = false
                                            acercaDe = true
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.menu_compartir_app)) },
                                        onClick = {
                                            menuAbierto = false
                                            compartirGastroVote(this@MainActivity)
                                        }
                                    )
                                }
                            }
                        )
                    }) { innerPadding ->
                    PantallaInicio(
                        modifier = Modifier.padding(innerPadding), nombre, conexion
                    )
                }

                if (acercaDe) {
                    DialogoAcercaDe(onCerrar = { acercaDe = false })
                }
            }
        }
    }



    private var conexion by mutableStateOf(TipoConectividad.SIN_CONEXION)

    private var nombre by mutableStateOf("")

    override fun onResume() {
        super.onResume()
        val prefs = PreferenciasApp(this)
        nombre = prefs.getNombre()

        conexion = conexionDispositivo(this)

    }

}

@Composable
fun PantallaInicio(modifier: Modifier, nombre : String, conexion: TipoConectividad, viewModel: MainViewModel = viewModel()){

    val context: Context = LocalContext.current

    val scrollState = rememberScrollState()

    val reseniados by viewModel.numeroBaresDistintosReseniados.collectAsState()
    val totalBares by viewModel.totalBares.collectAsState()



    Column(modifier = modifier
        .verticalScroll(scrollState)
        .background(MaterialTheme.colorScheme.background)) {


        //Sección Cabecera
        Cabecera()


        //Sección del saludo con el nombre
        if(nombre.isNotBlank()){
            TituloSeccion(stringResource(R.string.saludo_con_nombre, nombre))
        }else{
            TituloSeccion(stringResource(R.string.saludo_sin_nombre))
        }


        //Sección de la conexión
        EstadoConexion(conexion,modifier = Modifier.padding(12.dp))


        //Barra de Progreso
        BarraProgreso(reseniados, totalBares)

        //Boton de Enlace a la Pantalla de la Ruta
        BotonPrincipal(
            texto = stringResource(R.string.boton_ver_ruta),
            onClick = {
                val intent = Intent(context, RutaActivity::class.java)
                context.startActivity(intent) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )

    }
}


