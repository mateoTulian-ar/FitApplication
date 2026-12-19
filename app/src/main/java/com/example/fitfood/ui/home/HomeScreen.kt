package com.example.fitfood.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.base.components.TopBar
import com.example.fitfood.ui.theme.AzulGanarMusculo
import com.example.fitfood.ui.theme.FitFoodTheme
import com.example.fitfood.ui.theme.NaranjaPerderPeso
import com.example.fitfood.ui.theme.RosaResistencia

/**
 * Pantalla de inicio de la app. Por ahora el botón de iniciar sesión no hace nada.
 *
 * No dibuja la [TopBar] porque esa barra ya la pone el Scaffold de MainActivity para todas
 * las pantallas. Si la agregara acá, aparecería dos veces.
 *
 * @param modifier modificador recibido desde el AppNavHost.
 * @param onCreateAccountClick acción del botón "Crear cuenta".
 */
@Composable
fun HomeScreen(modifier: Modifier = Modifier, onCreateAccountClick: () -> Unit) {
    HomeContent(modifier = modifier, onCreateAccountClick = onCreateAccountClick)
}

/**
 * Contenido visual del inicio: la cabecera de bienvenida, la lista con lo que se puede hacer
 * en la app y, abajo de todo, los botones para iniciar sesión y crear cuenta.
 *
 * @param modifier modificador de la columna principal.
 * @param onCreateAccountClick acción del botón "Crear cuenta".
 */
@Composable
fun HomeContent(modifier: Modifier = Modifier, onCreateAccountClick: () -> Unit) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        CabeceraHome()

        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            FilaCaracteristica(
                icono = Icons.Default.EditNote,
                colorIcono = NaranjaPerderPeso,
                titulo = stringResource(R.string.home_crear_rutinas_titulo),
                descripcion = stringResource(R.string.home_crear_rutinas_descripcion)
            )
            FilaCaracteristica(
                icono = Icons.Default.FitnessCenter,
                colorIcono = AzulGanarMusculo,
                titulo = stringResource(R.string.home_registrar_serie_titulo),
                descripcion = stringResource(R.string.home_registrar_serie_descripcion)
            )
            FilaCaracteristica(
                icono = Icons.AutoMirrored.Filled.TrendingUp,
                colorIcono = RosaResistencia,
                titulo = stringResource(R.string.home_progreso_titulo),
                descripcion = stringResource(R.string.home_progreso_descripcion)
            )
        }

        // Empuja los botones hacia la parte de abajo de la pantalla
        Spacer(modifier = Modifier.weight(1f))

        Column(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { },
                shape = RoundedCornerShape(26.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text(text = stringResource(R.string.text_iniciar_sesion), style = MaterialTheme.typography.titleMedium)
            }
            OutlinedButton(
                onClick = onCreateAccountClick,
                shape = RoundedCornerShape(26.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text(text = stringResource(R.string.text_crear_cuenta), style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

/**
 * Cabecera verde del inicio, con las esquinas de abajo redondeadas igual que la del registro.
 * Tiene el círculo naranja con la pesa, el título de bienvenida y un subtítulo.
 */
@Composable
fun CabeceraHome() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.secondary,
                shape = RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp)
            )
            .padding(start = 24.dp, end = 24.dp, top = 8.dp, bottom = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(92.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.tertiary),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.FitnessCenter,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .size(44.dp)
                    .rotate(-45f)
            )
        }
        Text(
            text = stringResource(R.string.home_titulo),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSecondary
        )
        Text(
            text = stringResource(R.string.home_subtitulo),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.8f),
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Fila que muestra una cosa que se puede hacer en la app: un cuadrado de color con un icono
 * y, al lado, un título con una descripción corta.
 *
 * @param icono icono que va dentro del cuadrado.
 * @param colorIcono color de fondo del cuadrado.
 * @param titulo texto principal de la fila.
 * @param descripcion texto secundario que va debajo del título.
 */
@Composable
fun FilaCaracteristica(
    icono: ImageVector,
    colorIcono: Color,
    titulo: String,
    descripcion: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(colorIcono),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = Color.White
            )
        }
        Column {
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = descripcion,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/**
 * Preview de la pantalla de inicio en modo claro.
 */
@Preview(name = "Inicio - Claro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewHomeClaro() {
    FitFoodTheme {
        HomeContent(onCreateAccountClick = {})
    }
}

/**
 * Preview de la pantalla de inicio en modo oscuro.
 */
@Preview(name = "Inicio - Oscuro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewHomeOscuro() {
    FitFoodTheme(darkTheme = true) {
        HomeContent(onCreateAccountClick = {})
    }
}

/**
 * Preview de la cabecera verde del inicio.
 */
@Preview(showBackground = true)
@Composable
fun PreviewCabeceraHome() {
    FitFoodTheme {
        CabeceraHome()
    }
}

/**
 * Preview de una fila de característica del inicio.
 */
@Preview(showBackground = true)
@Composable
fun PreviewFilaCaracteristica() {
    FitFoodTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            FilaCaracteristica(
                icono = Icons.Default.EditNote,
                colorIcono = NaranjaPerderPeso,
                titulo = "Crea tus rutinas",
                descripcion = "Arma rutinas a tu medida"
            )
        }
    }
}
