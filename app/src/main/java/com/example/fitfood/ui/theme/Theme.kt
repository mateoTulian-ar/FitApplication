package com.example.fitfood.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

/**
 * Esquema de colores del modo oscuro. Al lado de cada línea está anotado en qué parte de la
 * interfaz se ve ese color.
 */
private val DarkColorScheme = darkColorScheme(
    primary = SalviaOscuro, // Color principal: botones, chips seleccionados, switch activado, borde del campo con foco
    onPrimary = TextoSobreSalviaOscuro, // Texto e iconos encima del primary (ej. el texto "Crear cuenta" del botón)
    secondary = SalviaCabeceraOscuro,  // Color secundario: fondo de la barra superior y de la cabecera
    onSecondary = TextoOscuro,  // Texto e iconos encima del secondary (título de la barra, flecha de volver)
    tertiary = NaranjaOscuro, // Color de acento: círculo del logo y botón flotante "Nueva rutina"
    background = FondoOscuro,  // Fondo general de las pantallas
    onBackground = TextoOscuro,  // Texto normal que va directamente sobre el fondo
    surface = FondoOscuro,  // Fondo de componentes: tarjetas, menús desplegables, diálogos
    onSurface = TextoOscuro,  // Texto dentro de esos componentes (ej. lo que escribes en un campo)
    onSurfaceVariant = TextoSecundarioOscuro, // Texto secundario: etiquetas de los campos, textos de ayuda, iconos de los campos
    surfaceVariant = SuperficieOscuro  // Fondo de zonas destacadas: recuadro del switch, tarjetas de la lista
)

/**
 * Esquema de colores del modo claro. Usa los mismos roles que [DarkColorScheme].
 */
private val LightColorScheme = lightColorScheme(
    primary = Salvia,   // Color principal: botones, chips seleccionados, switch activado, borde del campo con foco
    onPrimary = Color.White, // Texto e iconos encima del primary (ej. el texto "Crear cuenta" del botón)
    secondary = SalviaCabecera,  // Color secundario: fondo de la barra superior y de la cabecera
    onSecondary = Color.White,  // Texto e iconos encima del secondary (título de la barra, flecha de volver)
    tertiary = NaranjaClaro, // Color de acento: círculo del logo y botón flotante "Nueva rutina"
    background = FondoClaro, // Fondo general de las pantallas
    onBackground = TextoClaro, // Texto normal que va directamente sobre el fondo
    surface = FondoClaro,   // Fondo de componentes: tarjetas, menús desplegables, diálogos
    onSurface = TextoClaro,  // Texto dentro de esos componentes (ej. lo que escribes en un campo)
    onSurfaceVariant = TextoSecundarioClaro,  // Texto secundario: etiquetas de los campos, textos de ayuda, iconos de los campos
    surfaceVariant = SuperficieClaro // Fondo de zonas destacadas: recuadro del switch, tarjetas de la lista
)

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */


/**
 * Tema de FitFood. Envuelve el contenido con [MaterialTheme] y elige el esquema de colores
 * según el modo del sistema.
 *
 * @param darkTheme si es true se usan los colores oscuros. Por defecto toma lo que tenga
 * configurado el celular.
 * @param dynamicColor si es true y el dispositivo tiene Android 12 o superior, usa los colores
 * dinámicos que Android saca del fondo de pantalla. Está en false para que la app mantenga
 * siempre su propia paleta.
 * @param content contenido que se dibuja con el tema aplicado.
 */
@Composable
fun FitFoodTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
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