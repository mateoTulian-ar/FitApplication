package com.example.fitfood.ui.routines.list_routines

import com.example.fitfood.domain.error.routine.RoutineException
import com.example.fitfood.domain.model.Routine
import com.example.fitfood.ui.state.ProgressState

/**
 * Estado de la pantalla de lista de rutinas. La pantalla muestra varias rutinas, así que el
 * estado guarda la lista entera y no los campos de una sola.
 *
 * @property routines rutinas que se muestran en la lista.
 */
data class ListRoutinesState(
    val routines: List<Routine> = emptyList(),
    val progressState: ProgressState = ProgressState.None,
    val noData: Boolean = false,
    val error: RoutineException? = null
)
