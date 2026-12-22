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

    val editRoutineEvents = EditRoutineEvents(
        onLevelChange = { viewModel.onLevelChanged(it) },
        onObjetiveChange = { viewModel.onObjetiveChanged(it) },
        onExerciseChange = {viewModel.onExercisesSelected(exercisesOptions)},
        onActiveChange = viewModel::onActiveRoutineChanged
    )
    EditRoutineContent(
        modifier = modifier,
        levelOptions = levelTraining,
        editRoutineState = viewModel.state,
        editRoutineEvents = editRoutineEvents,
        objetiveOptions = objetivesOptions,
        exercisesOptions = exercisesOptions
    )
}

/**
 * Contenido visual de editar rutina. El nombre, el nivel, el objetivo y los ejercicios salen
 * del estado. La cabecera, la descripción, la duración, la fecha, el switch y los botones
 * todavía tienen valores de prueba y no están conectados al ViewModel.
 *
 * @param modifier modificador de la columna principal.
 * @param editRoutineState estado actual de la rutina.
 * @param editRoutineEvents funciones que se llaman cuando el user cambia algo.
 * @param levelOptions niveles que se muestran como chips.
 * @param objetiveOptions opciones del desplegable de objetivo.
 * @param exercisesOptions ejercicios disponibles para agregar a la rutina.
 */
@Composable
fun EditRoutineContent(
    modifier: Modifier = Modifier,
    editRoutineState: EditRoutineState,
    editRoutineEvents: EditRoutineEvents,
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
            routineName = "Quema grasa full body",
            summary = "Perder peso · 4 ejercicios · 45 min"
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            RoutineNameField(
                name = editRoutineState.routineName,
                onNameChange = { }
            )
            RoutineDescriptionField(
                description = "Circuito de cuerpo completo con cardio final.",
                onDescriptionChange = { }
            )

            DurationDateRow(
                duration = "45",
                onDurationChange = { },
                startDate = "02/09/2026",
                onStartDateChange = { }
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
                selectedLevel = editRoutineState.selectedLevel,
                onLevelChange = editRoutineEvents.onLevelChange
            )
        }

        SelectObjetive(
            objetiveOptions = objetiveOptions,
            selectedObjetive = editRoutineState.selectedObjetive,
            onObjetiveChange = editRoutineEvents.onObjetiveChange
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            SelectExercises(
                exerciseOptions = exercisesOptions  ,
                selectedExercises = editRoutineState.selectedExercises,
                onExerciseClick = editRoutineEvents.onExerciseChange
            )
        }

        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
            SwitchRow(
                title = "Rutina activa",
                subtitle = "Aparece en tu plan semanal",
                active = editRoutineState.activeRoutine,
                onActiveChange = editRoutineEvents.onActiveChange
            )
        }

        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
            EditRoutineButtons(
                onCancelClick = { },
                onSaveClick = { }
            )
        }
    }
}

/**
 * Datos de ejemplo que comparten las dos previews de editar rutina.
 */
private val sampleState = EditRoutineState(
    routineName = "Quema grasa full body",
    selectedObjetive = "Perder peso",
    selectedLevel = "Principiante",
    selectedExercises = listOf("Sentadilla", "Flexiones", "Cinta de correr"),
    activeRoutine = true
)

private val sampleEvents = EditRoutineEvents(
    onLevelChange = {},
    onObjetiveChange = {},
    onExerciseChange = {},
    onActiveChange = {}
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
            editRoutineState = sampleState,
            editRoutineEvents = sampleEvents,
            levelOptions = listOf("Principiante", "Intermedio", "Avanzado"),
            objetiveOptions = listOf("Perder peso", "Ganar masa muscular"),
            exercisesOptions = sampleExercises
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
            editRoutineState = sampleState,
            editRoutineEvents = sampleEvents,
            levelOptions = listOf("Principiante", "Intermedio", "Avanzado"),
            objetiveOptions = listOf("Perder peso", "Ganar masa muscular"),
            exercisesOptions = sampleExercises
        )
    }
}
