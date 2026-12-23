package com.example.fitfood.ui.routines.list_routines


import android.annotation.SuppressLint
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
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.domain.model.Routine
import com.example.fitfood.ui.base.screen.LoadingScreen
import com.example.fitfood.ui.base.screen.NoDataScreen
import com.example.fitfood.ui.base.data.FalseRoutines.falseRoutines
import com.example.fitfood.ui.routines.colorForGoal
import com.example.fitfood.ui.routines.edit_routine.components.RoutineHeader
import com.example.fitfood.ui.routines.iconForGoal
import com.example.fitfood.ui.routines.levelText
import com.example.fitfood.ui.routines.objetiveText
import com.example.fitfood.ui.state.ProgressState
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Pantalla con la lista de rutinas del user. Lee las rutinas del estado del ViewModel y se
 * las pasa a [ListRoutinesContent].
 *
 * @param modifier modificador recibido desde el AppNavHost.
 * @param viewModel ViewModel con las rutinas. Lo da Hilt desde el AppNavHost.
 * @param onClickCardToEdit se llama al tocar una tarjeta, con el id de esa rutina.
 */
@Composable
fun ListRoutinesScreen(
    modifier: Modifier = Modifier,
    viewModel: ListRoutinesViewModel,
    onClickCardToEdit: (Int) -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.loadRoutines()
    }
    ListRoutinesContent(
        routines = viewModel.uiState.routines,
        modifier = modifier,
        onClickCardToEdit = onClickCardToEdit,
        uiState = viewModel.uiState
    )
}

/**
 * Muestra la cabecera con el resumen de rutinas y, debajo, la lista.
 *
 * @param routines rutinas que se van a mostrar.
 * @param onClickCardToEdit se llama al tocar una tarjeta, con el id de esa rutina.
 */
@Composable
fun ListRoutinesContent(
    routines: List<Routine>,
    onClickCardToEdit: (Int) -> Unit,
    modifier: Modifier,
    uiState: ListRoutinesState
) {
    when {
        uiState.progressState == ProgressState.IsLoading -> LoadingScreen()
        uiState.noData -> NoDataScreen()
        else -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
            ) {
                RoutineHeader(
                    routineName = "Mis rutinas",
                    summary = "5 rutinas 3 activas"
                )
                ListRoutines(
                    routines = routines,
                    onClickCardToEdit = onClickCardToEdit
                )
            }
        }
    }
}


/**
 * Lista vertical de rutinas hecha con [LazyColumn], que solo dibuja las tarjetas que entran
 * en pantalla. A cada tarjeta le pasa el color que corresponde a su objetivo.
 *
 * @param modifier modificador opcional.
 * @param routines rutinas que se van a mostrar.
 * @param onClickCardToEdit se llama al tocar una tarjeta, con el id de esa rutina.
 */
@Composable
fun ListRoutines(
    modifier: Modifier = Modifier,
    routines: List<Routine>,
    onClickCardToEdit: (Int) -> Unit
) {

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            routines
        ) {
            CardListRoutine(
                routine = it,
                onClick = { onClickCardToEdit(it.id) }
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
 * El icono y el color salen del objetivo, y el nivel y el objetivo se pasan a texto con
 * [levelText] y [objetiveText] para no mostrar el nombre del enum.
 *
 * @param modifier modificador opcional.
 * @param routine rutina que se muestra en la tarjeta.
 * @param onClick acción al tocar la tarjeta.
 */
@Composable
fun CardListRoutine(
    modifier: Modifier = Modifier,
    routine: Routine,
    onClick: () -> Unit
) {
    // Color del objetivo. Se usa en el icono, el fondo y el borde.
    val iconColor = colorForGoal(routine.objetive)

    Card( // componente general
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = iconColor.copy(alpha = 0.12f), // Ayuda de la ia. No sabía como hacer para que
            // el color del icono, sea también el de la card de fondo, pero más claro, al principio había
            //declarado más colores, pero más claros, pero tuve que declarar muchos, entonces busqué la forma
            // de como hacerlo siempre con el mismo y encontré la solución del .copy con un alpha que aclara el color
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        border = BorderStroke(1.dp, color = iconColor.copy(alpha = 0.3f))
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
                    .background(iconColor),
                contentAlignment = Alignment.Center

            ) {
                Icon(
                    imageVector = iconForGoal(routine.objetive),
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
                    text = routine.name,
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
                        text = "${levelText(routine.level)} · ${routine.durationMinutes} min",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Text(
                    text = "${routine.exercises.size} ejercicios · ${objetiveText(routine.objetive)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            StateLabel(active = routine.active)
        }
    }
}

/**
 * Etiqueta que indica si la rutina está "Activa" o "Inactiva". Cuando está activa usa el color
 * principal; si no, un gris suave.
 *
 * @param active estado de la rutina.
 */
@Composable
fun StateLabel(active: Boolean) {
    Text( // etiqueta "Activa" / "Inactiva" de la derecha
        text = if (active) stringResource(R.string.activa) else stringResource(R.string.inactiva),
        style = MaterialTheme.typography.labelMedium,
        color = if (active) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(
                if (active) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
            )
            .padding(horizontal = 10.dp, vertical = 4.dp),
        textAlign = TextAlign.Center
    )
}

/**
 * Preview de la lista de rutinas en modo claro, con las rutinas de prueba.
 */
@SuppressLint("UnrememberedMutableState")
@Preview(name = "Lista rutinas - Claro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewListRoutinesLight() {
    FitFoodTheme {
        val uiState by mutableStateOf(ListRoutinesState())
        ListRoutinesContent(
            routines = falseRoutines,
            onClickCardToEdit = {},
            modifier = Modifier,
            uiState = uiState
        )
    }
}

/**
 * Preview de la lista de rutinas en modo oscuro.
 */
@SuppressLint("UnrememberedMutableState")
@Preview(name = "Lista rutinas - Oscuro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewListRoutinesDark() {
    FitFoodTheme(darkTheme = true) {
        val uiState by mutableStateOf(ListRoutinesState())
        ListRoutinesContent(
            routines = falseRoutines,
            onClickCardToEdit = {},
            modifier = Modifier,
            uiState = uiState
        )
    }
}

/**
 * Preview de una sola tarjeta de rutina.
 */
@Preview(showBackground = true)
@Composable
fun PreviewCardListRoutine() {
    FitFoodTheme {
        CardListRoutine(
            modifier = Modifier.padding(16.dp),
            routine = falseRoutines.first(),
            onClick = {}
        )
    }
}

/**
 * Preview de la etiqueta de estado en sus dos variantes: activa e inactiva.
 */
@Preview(showBackground = true)
@Composable
fun PreviewStateLabel() {
    FitFoodTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StateLabel(active = true)
            StateLabel(active = false)
        }
    }
}
