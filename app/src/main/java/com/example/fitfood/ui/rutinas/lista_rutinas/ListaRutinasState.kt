package com.example.fitfood.ui.rutinas.lista_rutinas

import com.example.fitfood.domain.error.rutina.RutinaException
import com.example.fitfood.domain.model.Rutina
import com.example.fitfood.ui.state.ProgressState

/**
 * Estado de la pantalla de lista de rutinas. La pantalla muestra varias rutinas, así que el
 * estado guarda la lista entera y no los campos de una sola.
 *
 * @property rutinas rutinas que se muestran en la lista.
 */
data class ListaRutinasState(
    val rutinas: List<Rutina> = emptyList(),
    val progressState: ProgressState = ProgressState.None,
    val noData: Boolean = false,
    val error: RutinaException? = null
)
