package com.example.gastrovotedavidns

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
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

@Composable
fun pantallaReseña(modifier: Modifier){
    val scrollState = rememberScrollState()

    Column(modifier = modifier.verticalScroll(scrollState)) {
        Image(
            painter = painterResource(R.drawable.banner_gastrovote_resenia),
            contentDescription = stringResource(R.string.banner_actividad_rese_a)
        )
        Text(text= stringResource(R.string.gastrovote),style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
        Text(text= stringResource(R.string.ruta_de_la_tapa), color = MaterialTheme.colorScheme.secondary, style = MaterialTheme.typography.titleMedium)
        Text(text= stringResource(R.string.elige_el_bar), color = MaterialTheme.colorScheme.tertiary,style = MaterialTheme.typography.titleSmall)

    }
}