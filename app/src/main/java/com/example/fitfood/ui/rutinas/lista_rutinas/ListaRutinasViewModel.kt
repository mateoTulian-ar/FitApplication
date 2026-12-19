package com.example.fitfood.ui.rutinas.lista_rutinas

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitfood.domain.repository.rutina.RutinaRepository
import com.example.fitfood.domain.result.BaseResult
import com.example.fitfood.ui.data.RutinasFalsas
import com.example.fitfood.ui.state.ProgressState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel de la lista de rutinas. Lleva [HiltViewModel] y un constructor con [Inject] para
 * que Hilt lo pueda crear. Por ahora carga las rutinas de prueba de [RutinasFalsas].
 */
@HiltViewModel
class ListaRutinasViewModel @Inject constructor(
    val repository: RutinaRepository
) : ViewModel() {
    var uiState by mutableStateOf(ListaRutinasState())
        private set

    fun loadRutinas() {
        uiState = uiState.copy(progressState = ProgressState.IsLoading, error = null)

        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.getRutinas()
            uiState = when (result) {
                is BaseResult.Success -> uiState.copy(
                    progressState = ProgressState.None,
                    rutinas = result.data,
                    noData = result.data.isEmpty()
                )

                is BaseResult.Error -> uiState.copy(
                    progressState = ProgressState.None,
                    error = result.exception
                )
            }
        }
    }
}
