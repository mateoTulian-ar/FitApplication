package com.example.fitfood.ui.routines.edit_routine

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.routines.edit_routine.components.EditRoutineButtons
import com.example.fitfood.ui.routines.edit_routine.components.RoutineHeader
import com.example.fitfood.ui.routines.edit_routine.components.RoutineDescriptionField
import com.example.fitfood.ui.routines.edit_routine.components.RoutineNameField
import com.example.fitfood.ui.routines.edit_routine.components.SelectExercises
import com.example.fitfood.ui.routines.edit_routine.components.SelectLevel
import com.example.fitfood.ui.routines.edit_routine.components.DurationDateRow
import com.example.fitfood.ui.routines.edit_routine.components.SwitchRow
import com.example.fitfood.ui.theme.FitFoodTheme
import com.example.fitfood.ui.user.register.components.SelectObjetive

/**
 * Pantalla para editar una rutina. Define las listas de niveles, objetivos y ejercicios,
 * conecta los eventos con el ViewModel y le pasa todo a [EditRoutineContent].
 *
 * @param modifier modificador recibido desde el AppNavHost.
 * @param viewModel ViewModel de la pantalla. Lo da Hilt desde el AppNavHost.
 */
@Composable
fun EditRoutineScreen(modifier: Modifier = Modifier, viewModel: EditRoutineViewModel) {
    val levelTraining = listOf("Principiante", "Intermedio", "Avanzado")
    val objetivesOptions =
        listOf("Perder peso", "Ganar masa muscular", "Mantener peso", "Mejorar resistencia")
    val exercisesOptions = listOf(
        "Sentadilla",
        "Flexiones",
        "Remo con mancuerna",
        "Cinta de correr",
        "Press de banca",
        "Dominadas",
        "Zancadas",
        "Press militar",
        "Curl de bíceps",
        "Plancha abdominal"
    )

    val uiActions = EditRoutineActions(
        onCancelClick = {},
        onSaveClick = {}
    )
    val uiEvents = EditRoutineEvents(
        onLevelChange = viewModel::onLevelChanged,
        onObjetiveChange = viewModel::onObjetiveChanged,
        onExerciseChange = { viewModel.onExercisesSelected(exercisesOptions) },
        onActiveChange = viewModel::onActiveRoutineChanged,
        onNameChange = viewModel::onNameChanged,
        onDateChange = viewModel::onDateChanged,
        onDurationChange = viewModel::onDurationChanged,
        onDescriptionChange = viewModel::onDescriptionChanged
    )
    EditRoutineContent(
        modifier = modifier,
        levelOptions = levelTraining,
        uiState = viewModel.state,
        uiEvents = uiEvents,
        objetiveOptions = objetivesOptions,
        exercisesOptions = exercisesOptions,
        uiActions = uiActions
    )
}

/**
 * Contenido visual de editar rutina. El nombre, el nivel, el objetivo y los ejercicios salen
 * del estado. La cabecera, la descripción, la duración, la fecha, el switch y los botones
 * todavía tienen valores de prueba y no están conectados al ViewModel.
 *
 * @param modifier modificador de la columna principal.
 * @param uiState estado actual de la rutina.
 * @param uiEvents funciones que se llaman cuando el user cambia algo.
 * @param levelOptions niveles que se muestran como chips.
 * @param objetiveOptions opciones del desplegable de objetivo.
 * @param exercisesOptions ejercicios disponibles para agregar a la rutina.
 */
@Composable
fun EditRoutineContent(
    modifier: Modifier = Modifier,
    uiState: EditRoutineState,
    uiEvents: EditRoutineEvents,
    uiActions: EditRoutineActions,
    levelOptions: List<String>,
    objetiveOptions: List<String>,
    exercisesOptions: List<String>
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        RoutineHeader(
            routineName = uiState.routineName,
            summary = routineSummary(uiState)
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            RoutineNameField(
                name = uiState.routineName,
                onNameChange = uiEvents.onNameChange
            )
            RoutineDescriptionField(
                description = uiState.descriptionRoutine,//..."Circuito de cuerpo completo con cardio final.",
                onDescriptionChange = uiEvents.onDescriptionChange
            )

            DurationDateRow(
                duration = uiState.durationRoutine,
                onDurationChange = uiEvents.onDurationChange,
                startDate = uiState.startDate,
                onStartDateChange = uiEvents.onDateChange
            )
        }

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.nivel_text),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            SelectLevel(
                levelOptions = levelOptions,
                selectedLevel = uiState.selectedLevel,
                onLevelChange = uiEvents.onLevelChange
            )
        }

        SelectObjetive(
            objetiveOptions = objetiveOptions,
            selectedObjetive = uiState.selectedObjetive,
            onObjetiveChange = uiEvents.onObjetiveChange
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            SelectExercises(
                exerciseOptions = exercisesOptions,
                selectedExercises = uiState.selectedExercises,
                onExerciseClick = uiEvents.onExerciseChange
            )
        }

        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
            SwitchRow(
                title = "Rutina activa",
                subtitle = "Aparece en tu plan semanal",
                active = uiState.activeRoutine,
                onActiveChange = uiEvents.onActiveChange
            )
        }

        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
            EditRoutineButtons(
                onCancelClick = uiActions.onCancelClick,
                onSaveClick = uiActions.onSaveClick
            )
        }
    }
}

/**
 * Arma el resumen de la cabecera, por ejemplo "Perder peso · 4 ejercicios · 45 min". Se
 * calcula a partir del estado, así que se actualiza solo cuando cambia el objetivo, los
 * ejercicios o la duración.
 *
 * @param state estado actual de la rutina.
 * @return el texto que se muestra debajo del nombre de la rutina.
 */
fun routineSummary(state: EditRoutineState): String =
    "${state.selectedObjetive} · ${state.selectedExercises.size} ejercicios · ${state.durationRoutine} min"

// -------------------------------------------------------------------------------------------------------------

/**
 * Datos de ejemplo que comparten las dos previews de editar rutina.
 */
private val sampleState = EditRoutineState(
    routineName = "Quema grasa full body",
    selectedObjetive = "Perder peso",
    selectedLevel = "Principiante",
    selectedExercises = listOf("Sentadilla", "Flexiones", "Cinta de correr"),
    activeRoutine = true,
    descriptionRoutine = "",
    startDate = "",
    durationRoutine = "45"
)

private val sampleEvents = EditRoutineEvents(
    onLevelChange = {},
    onObjetiveChange = {},
    onExerciseChange = {},
    onActiveChange = {},
    onNameChange = {},
    onDateChange = {},
    onDurationChange = {},
    onDescriptionChange = {}
)

private val sampleActions = EditRoutineActions(
    onCancelClick = {},
    onSaveClick = {}
)

private val sampleExercises = listOf("Sentadilla", "Flexiones", "Cinta de correr", "Dominadas")

/**
 * Preview de editar rutina en modo claro, con datos de ejemplo.
 */
@Preview(name = "Editar rutina - Claro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewEditRoutineLight() {
    FitFoodTheme {
        EditRoutineContent(
            uiState = sampleState,
            uiEvents = sampleEvents,
            uiActions = sampleActions,
            levelOptions = listOf("Principiante", "Intermedio", "Avanzado"),
            objetiveOptions = listOf("Perder peso", "Ganar masa muscular"),
            exercisesOptions = sampleExercises,
        )
    }
}

/**
 * Preview de editar rutina en modo oscuro, con los mismos datos de ejemplo.
 */
@Preview(name = "Editar rutina - Oscuro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewEditRoutineDark() {
    FitFoodTheme(darkTheme = true) {
        EditRoutineContent(
            uiState = sampleState,
            uiEvents = sampleEvents,
            uiActions = sampleActions,
            levelOptions = listOf("Principiante", "Intermedio", "Avanzado"),
            objetiveOptions = listOf("Perder peso", "Ganar masa muscular"),
            exercisesOptions = sampleExercises,
        )
    }
}
