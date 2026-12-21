package com.example.gastrovotedavidns.ui.logros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.ui.components.CabeceraSuperior
import com.example.gastrovotedavidns.ui.theme.GastroVoteDavidNSTheme

class LogrosActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            GastroVoteDavidNSTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CabeceraSuperior(
                            titulo = stringResource(R.string.mis_logros),
                            onAtras = { finish() }
                        )
                    }
                ) { innerPadding ->
                    PantallaLogros(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
