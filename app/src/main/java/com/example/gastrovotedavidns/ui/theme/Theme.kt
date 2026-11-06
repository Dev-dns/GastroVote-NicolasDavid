package com.example.gastrovotedavidns.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext


private val DarkColorScheme = darkColorScheme( // Para el modo oscuro utilizaremos los mismos colores pero de manera invertida para mantener el estilo pero haciiendo un cambio coherente
    primary = BotonPrincipal,
    onPrimary = TextoBotonPrincipal,
    secondary = BotonSecundario,
    onSecondary = TextoBotonSecundario,
    background = TextoPrincipal,
    surface = TextoSecundario,
    onBackground = Fondo,
    onSurface = Fondo,
    tertiary = VerdeClaro
) // Utilizamos las varaibles por defecto y ademas las que nos indican mas abajo en el comentario que podemos utilizar

private val LightColorScheme = lightColorScheme(
    primary = BotonPrincipal,
    onPrimary = TextoBotonPrincipal,
    secondary = BotonSecundario,
    onSecondary = TextoBotonSecundario,
    background = Fondo,
    surface = Superficie,
    onBackground = TextoPrincipal,
    onSurface = TextoPrincipal,
    tertiary = BotonPrincipal

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun GastroVoteDavidNSTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, //Hay que cambiar esta variable a false para que el sistema sepa que tiene que utilizar mis nuevos colores establecidos
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}