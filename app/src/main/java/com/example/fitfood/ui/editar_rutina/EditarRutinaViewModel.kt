package com.example.fitfood.ui.editar_rutina

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel de la pantalla de editar rutina. Lleva [HiltViewModel] y un constructor con
 * [Inject] para que Hilt lo pueda crear. Por ahora solo maneja el nivel y el objetivo.
 */
@HiltViewModel
class EditarRutinaViewModel @Inject constructor() : ViewModel() {
    /**
     * Estado actual de la pantalla. Se lee desde afuera, pero solo el ViewModel lo puede cambiar.
     */
    var state by mutableStateOf(EditarRutinaState())
        private set

    /**
     * Actualiza el nivel seleccionado.
     *
     * @param nuevoNivel nivel que tocó el usuario.
     */
    fun onNivelChanged(nuevoNivel: String) {
        state = state.copy(nivelSeleccionado = nuevoNivel)
    }

    /**
     * Actualiza el objetivo seleccionado.
     *
     * @param nuevoObjetivos objetivo elegido en el desplegable.
     */
    fun onObjetivoChanged(nuevoObjetivos: String) {
        state = state.copy(objetivoSeleccionado = nuevoObjetivos)
    }

    fun onActiveChange(activada: Boolean) {
        state = state.copy(rutinaActivada = activada)
    }

    fun onEjercicioChange(nuevoEjercicio: List<String>) {
        state = state.copy(ejerciciosSeleccionados = nuevoEjercicio)
    }
}
