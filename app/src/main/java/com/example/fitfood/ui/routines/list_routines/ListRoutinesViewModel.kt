package com.example.fitfood.ui.routines.list_routines

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitfood.domain.repository.routine.RoutineRepository
import com.example.fitfood.domain.result.BaseResult
import com.example.fitfood.ui.base.data.FalseRoutines
import com.example.fitfood.ui.state.ProgressState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel de la lista de rutinas. Lleva [HiltViewModel] y un constructor con [Inject] para
 * que Hilt lo pueda crear. Por ahora carga las rutinas de prueba de [FalseRoutines].
 */
@HiltViewModel
class ListRoutinesViewModel @Inject constructor(
    val repository: RoutineRepository
) : ViewModel() {
    var uiState by mutableStateOf(ListRoutinesState())
        private set

    fun loadRoutines() {
        uiState = uiState.copy(progressState = ProgressState.IsLoading, error = null)

        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.getRoutines()
            uiState = when (result) {
                is BaseResult.Success -> uiState.copy(
                    progressState = ProgressState.None,
                    routines = result.data,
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
