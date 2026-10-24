package com.example.gastrovotedavidns

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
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
    Column(modifier = modifier) {
        Image(
            painter = painterResource(R.drawable.banner_gastrovote_resenia),
            contentDescription = "Banner Actividad Reseña"
        )
        Text(text="Gastrovote", color = colorResource(R.color.texto_principal),modifier = Modifier.padding(16.dp))
        Text(text="Ruta de la tapa", color = colorResource(R.color.texto_secundario),modifier = Modifier.padding(12.dp))

    }
}