package com.example.fitfood.ui.lista_rutinas


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MonitorHeart
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.editar_rutina.components.CabeceraRutina
import com.example.fitfood.ui.theme.AzulGanarMusculo
import com.example.fitfood.ui.theme.FitFoodTheme
import com.example.fitfood.ui.theme.NaranjaPerderPeso
import com.example.fitfood.ui.theme.RosaResistencia
import com.example.fitfood.ui.theme.VerdeMantener

/**
 * Pantalla con la lista de rutinas del usuario. Por ahora arma una lista de rutinas de prueba
 * y se la pasa a [ListaRutinasContent].
 *
 * @param modifier modificador recibido desde el AppNavHost. Todavía no se le aplica al contenido.
 */
@Composable
fun ListaRutinasScreen(modifier: Modifier = Modifier) {
    val rutinasFalsas = listOf(
        Rutina(
            1,
            Icons.Default.LocalFireDepartment,
            "Quema grasa full body",
            "Principiante",
            "45 min",
            "4 ejercicios",
            "Perder peso",
            true
        ),
        Rutina(
            2,
            Icons.Default.FitnessCenter,
            "Torso-pierna hipertrofia",
            "Intermedio",
            "60 min",
            "4 ejercicios",
            "Ganar masa muscular",
            true
        ),
        Rutina(
            3,
            Icons.Default.Favorite,
            "Cardio y core",
            "Principiante",
            "35 min",
            "3 ejercicios",
            "Mejorar resistencia",
            true
        ),
        Rutina(
            4,
            Icons.Default.Balance,
            "Mantenimiento general",
            "Intermedio",
            "50 min",
            "4 ejercicios",
            "Mantener peso",
            false
        ),
        Rutina(
            5,
            Icons.Default.FitnessCenter,
            "Fuerza avanzada 5x5",
            "Avanzado",
            "75 min",
            "5 ejercicios",
            "Ganar masa muscular",
            false
        ),

        )
    ListaRutinasContent(rutinas = rutinasFalsas)
}

/**
 * Muestra la cabecera con el resumen de rutinas y, debajo, la lista.
 *
 * @param rutinas rutinas que se van a mostrar.
 */
@Composable
fun ListaRutinasContent(rutinas: List<Rutina>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        CabeceraRutina(
            nombreRutina = "Mis rutinas",
            resumen = "5 rutinas 3 activas"
        )
        ListaRutinas(rutinas = rutinas)
    }
}


/**
 * Lista vertical de rutinas hecha con [LazyColumn], que solo dibuja las tarjetas que entran
 * en pantalla. A cada tarjeta le pasa el color que corresponde a su objetivo.
 *
 * @param modifier modificador opcional.
 * @param rutinas rutinas que se van a mostrar.
 */
@Composable
fun ListaRutinas(
    modifier: Modifier = Modifier,
    rutinas: List<Rutina>
) {

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            rutinas
        ) {
            CardListaRutina(
                icono = it.icono,
                colorIcono = colorSegunObjetivo(it.objetivo),
                nombreRutina = it.nombre,
                nivelRutina = it.nivel,
                duracionRutina = it.duracion,
                numeroEjercicio = it.numeroEjercicios,
                objetivoDelEjercicio = it.objetivo,
                activa = it.activa
            )
        }
    }
}

/**
 * Tarjeta con los datos de una rutina: icono, nombre, nivel, duración, cantidad de ejercicios,
 * objetivo y la etiqueta de activa o inactiva.
 *
 * El fondo y el borde usan el mismo color del icono pero más transparente (con
 * `copy(alpha = ...)`), así cada objetivo tiene su color sin declarar tonos de más.
 *
 * @param modifier modificador opcional.
 * @param icono icono de la rutina.
 * @param colorIcono color del objetivo. Se usa en el icono, el fondo y el borde.
 * @param nombreRutina nombre de la rutina.
 * @param nivelRutina nivel de la rutina.
 * @param duracionRutina duración, por ejemplo "45 min".
 * @param numeroEjercicio cantidad de ejercicios, por ejemplo "4 ejercicios".
 * @param objetivoDelEjercicio objetivo de la rutina.
 * @param activa si la rutina está activa o no.
 */
@Composable
fun CardListaRutina(
    modifier: Modifier = Modifier,
    icono: ImageVector,
    colorIcono: Color,
    nombreRutina: String,
    nivelRutina: String,
    duracionRutina: String,
    numeroEjercicio: String,
    objetivoDelEjercicio: String,
    activa: Boolean
) {
    Card( // componente general
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorIcono.copy(alpha = 0.12f), // Ayuda de la ia. No sabía como hacer para que
            // el color del icono, sea también el de la card de fondo, pero más claro, al principio había
            //declarado más colores, pero más claros, pero tuve que declarar muchos, entonces busqué la forma
            // de como hacerlo siempre con el mismo y encontré la solución del .copy con un alpha que aclara el color
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        border = BorderStroke(1.dp, color = colorIcono.copy(alpha = 0.3f))
    ) {
        Row( // fila que contiene todo
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(65.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(colorIcono),
                contentAlignment = Alignment.Center

            ) {
                Icon(
                    imageVector = icono,
                    contentDescription = stringResource(R.string.icono_representa_tipo_ejercicio),
                    tint = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier.size(32.dp)
                )
            }

            Column( // columna que contiene todos los datos
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = nombreRutina,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(// nivel y duración con el icono del cronómetro
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Timer,
                        contentDescription = stringResource(R.string.icono_cronometro),
                        modifier = Modifier.size(16.dp)
                    )

                    Text(
                        text = "$nivelRutina · $duracionRutina",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Text(
                    text = "$numeroEjercicio · $objetivoDelEjercicio",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            EtiquetaEstado(activa = activa)
        }
    }
}

/**
 * Etiqueta que indica si la rutina está "Activa" o "Inactiva". Cuando está activa usa el color
 * principal; si no, un gris suave.
 *
 * @param activa estado de la rutina.
 */
@Composable
fun EtiquetaEstado(activa: Boolean) {
    Text( // etiqueta "Activa" / "Inactiva" de la derecha
        text = if (activa) stringResource(R.string.activa) else stringResource(R.string.inactiva),
        style = MaterialTheme.typography.labelMedium,
        color = if (activa) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(
                if (activa) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
            )
            .padding(horizontal = 10.dp, vertical = 4.dp),
        textAlign = TextAlign.Center
    )
}

/**
 * Devuelve el color de cada objetivo, para que el icono y la tarjeta no sean siempre del mismo
 * color. Si el objetivo no coincide con ninguno, usa el verde de mantener peso.
 *
 * @param objetivo texto del objetivo de la rutina.
 * @return el color que le corresponde.
 */
fun colorSegunObjetivo(objetivo: String): Color {
    return when (objetivo) {
        "Perder peso" -> NaranjaPerderPeso
        "Ganar masa muscular" -> AzulGanarMusculo
        "Mejorar resistencia" -> RosaResistencia
        else -> VerdeMantener
    }
}


/**
 * Preview de la lista completa con rutinas de prueba.
 */
@Preview(showBackground = true)
@Composable
fun ListaRutinasPreview() {
    val rutinasFalsas = listOf(
        Rutina(
            1,
            Icons.Default.LocalFireDepartment,
            "Quema grasa full body",
            "Principiante",
            "45 min",
            "4 ejercicios",
            "Perder peso",
            true
        ),
        Rutina(
            2,
            Icons.Default.FitnessCenter,
            "Torso-pierna hipertrofia",
            "Intermedio",
            "60 min",
            "4 ejercicios",
            "Ganar masa muscular",
            true
        ),
        Rutina(
            3,
            Icons.Default.Favorite,
            "Cardio y core",
            "Principiante",
            "35 min",
            "3 ejercicios",
            "Mejorar resistencia",
            true
        ),
        Rutina(
            4,
            Icons.Default.MonitorWeight,
            "Mantenimiento general",
            "Intermedio",
            "50 min",
            "4 ejercicios",
            "Mantener peso",
            false
        ),
        Rutina(
            5,
            Icons.Default.FitnessCenter,
            "Fuerza avanzada 5x5",
            "Avanzado",
            "75 min",
            "5 ejercicios",
            "Ganar masa muscular",
            false
        )
    )
    FitFoodTheme {
        ListaRutinas(rutinas = rutinasFalsas)
    }
}

/**
 * Preview de una sola tarjeta de rutina en estado inactivo.
 */
@Preview(showBackground = true)
@Composable
fun CardListaRutinaPreview() {
    FitFoodTheme {
        CardListaRutina(
            modifier = Modifier.padding(16.dp),
            icono = Icons.Default.MonitorHeart,
            colorIcono = colorSegunObjetivo("Mejorar resistencia"),
            nombreRutina = "Cardio y core",
            nivelRutina = "Intermedio",
            duracionRutina = "45 min",
            numeroEjercicio = "4 ejercicios",
            objetivoDelEjercicio = "Mejorar resistencia",
            activa = false
        )
    }
}
