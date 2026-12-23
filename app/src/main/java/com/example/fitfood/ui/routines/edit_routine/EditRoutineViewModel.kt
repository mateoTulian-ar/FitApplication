package com.example.fitfood.ui.routines.edit_routine

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.fitfood.ui.base.data.FalseRoutines
import com.example.fitfood.ui.navigation.Routes
import com.example.fitfood.ui.routines.levelText
import com.example.fitfood.ui.routines.objetiveText
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel de la pantalla de editar rutina. Lleva [HiltViewModel] y un constructor con
 * [Inject] para que Hilt lo pueda crear. Por ahora solo maneja el nivel y el objetivo.
 *
 * @param savedStateHandle lo da Hilt y trae los argumentos de la ruta. De ahí se saca el id
 * de la rutina que se va a editar.
 */
@HiltViewModel
class EditRoutineViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    /**
     * Id de la rutina a editar, recibido en la ruta `edit/{rutinaId}`.
     */
    private val routineId: Int = checkNotNull(savedStateHandle[Routes.ROUTINE_ID_ARG])

    /**
     * Estado actual de la pantalla. Se lee desde afuera, pero solo el ViewModel lo puede cambiar.
     */
    var state by mutableStateOf(EditRoutineState())
        private set

    init {
        FalseRoutines.findById(routineId)?.let { routine ->
            state = state.copy(
                routineName = routine.name,
                descriptionRoutine = routine.description,
                selectedLevel = levelText(routine.level),
                selectedObjetive = objetiveText(routine.objetive),
                startDate = routine.startDate,
                durationRoutine = routine.durationMinutes.toString(),
                selectedExercises = routine.exercises.map { it.name },
                activeRoutine = routine.active
            )
        }
    }

    /**
     * Actualiza el nivel seleccionado.
     *
     * @param newLevel nivel que tocó el user.
     */
    fun onLevelChanged(newLevel: String) {
        state = state.copy(selectedLevel = newLevel)
    }

    /**
     * Actualiza el objetivo seleccionado.
     *
     * @param newObjetive objetivo elegido en el desplegable.
     */
    fun onObjetiveChanged(newObjetive: String) {
        state = state.copy(selectedObjetive = newObjetive)
    }

    fun onActiveRoutineChanged(active: Boolean) {
        state = state.copy(activeRoutine = active)
    }

    /**
     * Marca o desmarca un ejercicio: si ya estaba elegido lo quita y, si no, lo agrega.
     *
     * @param exercise ejercicio que tocó el user.
     */
    fun onExerciseClick(exercise: String) {
        val newExercises = if (exercise in state.selectedExercises) {
            state.selectedExercises - exercise
        } else {
            state.selectedExercises + exercise
        }
        state = state.copy(selectedExercises = newExercises)
    }

    fun onNameChanged(newName: String) {
        state = state.copy(routineName = newName)
    }
    fun onDateChanged(newDate: String) {
        state = state.copy(startDate = newDate)
    }
    fun onDurationChanged(newDuration: String) {
        state = state.copy(durationRoutine = newDuration)
    }
    fun onDescriptionChanged(newDescription: String) {
        state = state.copy(descriptionRoutine = newDescription)
    }
}
