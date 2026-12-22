package com.example.fitfood.ui.routines.edit_routine

/**
 * Eventos que puede disparar el user en la pantalla de editar rutina.
 *
 * @property onLevelChange el user eligió otro nivel.
 * @property onObjetiveChange el user eligió otro objetivo.
 * @property onExerciseChange el user tocó un ejercicio para marcarlo o desmarcarlo.
 */
data class EditRoutineEvents(
    val onNameChange: (String) -> Unit,
    val onLevelChange: (String) -> Unit,
    val onObjetiveChange: (String) -> Unit,
    val onExerciseChange: (String) -> Unit,
    val onActiveChange: (Boolean) -> Unit,
    val onDateChange: (String) -> Unit,
    val onDurationChange: (String) -> Unit,
    val onDescriptionChange: (String) -> Unit
)
