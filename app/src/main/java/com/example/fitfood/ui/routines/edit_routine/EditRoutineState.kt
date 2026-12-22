package com.example.fitfood.ui.routines.edit_routine

/**
 * Estado de la pantalla de editar rutina.
 *
 * @property routineName nombre de la rutina.
 * @property selectedObjetive objetivo elegido en el desplegable.
 * @property selectedLevel nivel elegido (principiante, intermedio o avanzado).
 * @property selectedExercises nombres de los ejercicios que forman la rutina.
 */
data class EditRoutineState(
    val routineName: String = "",
    val selectedObjetive: String = "",
    val selectedLevel: String = "",
    val selectedExercises: List<String> = emptyList(),
    val activeRoutine: Boolean = false
)
