package com.example.fitfood.ui.editar_rutina

import android.view.View
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class EditarRutinaViewModel @Inject constructor(): ViewModel() {
    var state by mutableStateOf(EditarRutinaState())
        private set

    fun onNivelChanged(nuevoNivel: String){
        state = state.copy(nivelSeleccionado = nuevoNivel )
    }
    fun onObjetivoChanged(nuevoObjetivos: String){
        state = state.copy(objetivoSeleccionado = nuevoObjetivos)
    }
}