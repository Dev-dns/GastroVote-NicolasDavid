package com.example.gastrovotedavidns

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteDavidNSTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    pantallaReseña(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun previewReseña(){
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        pantallaReseña(
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun pantallaReseña(modifier: Modifier){
    val scrollState = rememberScrollState()
    val listaBares: Array<String> = stringArrayResource(R.array.lista_bares)
    var posicionBar by remember { mutableIntStateOf(0) }
    var numeroTotalBares = listaBares.size

    Column(modifier = modifier.verticalScroll(scrollState).background(MaterialTheme.colorScheme.background)) {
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
        Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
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
                onClick = {
                    if(posicionBar+1 < numeroTotalBares){
                        posicionBar++;
                    }else{
                        posicionBar = 0;
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text(stringResource(R.string.mayor_que))
            }
        }



    }
}