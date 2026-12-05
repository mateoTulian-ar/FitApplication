package com.example.fitfood.ui.registro

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class RegistroUserViewModel : ViewModel() {

    var state by mutableStateOf(RegistroUserState())
        private set

    fun onNombreChanged(nuevoNombre: String){
        state = state.copy(nombre = nuevoNombre)
    }
    fun onApellidoChanged(nuevoApellido: String){
        state = state.copy(apellidos = nuevoApellido)
    }
    fun onEmailChanged(nuevoEmail: String){
        state = state.copy(email = nuevoEmail)
    }
    fun onContraseñaChanged(nuevaPassword: String){
        state = state.copy(contraseña = nuevaPassword)
    }
    fun onFechaChanged(nuevaFecha: String){
        state = state.copy(fechaNacimiento = nuevaFecha)
    }
    fun onSexoChanged(nuevoSexo: String){
        state = state.copy(sexoSeleccionado = nuevoSexo)
    }
    fun onObjetivoChanged(nuevoObjetivos: String){
        state = state.copy(objetivoSeleccionado = nuevoObjetivos)
    }
    fun onNotificacionesChanged(nuevaNotificacion: Boolean){
        state = state.copy(notificaciones = nuevaNotificacion)
    }
}