package com.example.fitfood.ui.rutinas.lista_rutinas

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.fitfood.ui.data.RutinasFalsas
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel de la lista de rutinas. Lleva [HiltViewModel] y un constructor con [Inject] para
 * que Hilt lo pueda crear. Por ahora carga las rutinas de prueba de [RutinasFalsas].
 */
@HiltViewModel
class ListaRutinasViewModel @Inject constructor() : ViewModel() {
    var state by mutableStateOf(ListaRutinasState())
        private set

    init {
        state = state.copy(rutinas = RutinasFalsas.rutinasFalsas)
    }
}
