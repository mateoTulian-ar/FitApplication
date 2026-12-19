package com.example.fitfood.ui.rutinas.editar_rutina

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.fitfood.ui.data.RutinasFalsas
import com.example.fitfood.ui.navigation.Routes
import com.example.fitfood.ui.rutinas.textoNivel
import com.example.fitfood.ui.rutinas.textoObjetivo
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
class EditarRutinaViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    /**
     * Id de la rutina a editar, recibido en la ruta `edit/{rutinaId}`.
     */
    private val rutinaId: Int = checkNotNull(savedStateHandle[Routes.ARGUMENTO_RUTINA_ID])

    /**
     * Estado actual de la pantalla. Se lee desde afuera, pero solo el ViewModel lo puede cambiar.
     */
    var state by mutableStateOf(EditarRutinaState())
        private set

    init {
        RutinasFalsas.buscarPorId(rutinaId)?.let { rutina ->
            state = state.copy(
                nombreRutina = rutina.nombre,
                nivelSeleccionado = textoNivel(rutina.nivel),
                objetivoSeleccionado = textoObjetivo(rutina.objetivo),
                rutinaActivada = rutina.activa
            )
        }
    }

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
