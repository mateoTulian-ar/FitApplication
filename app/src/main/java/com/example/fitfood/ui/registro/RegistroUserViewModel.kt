package com.example.fitfood.ui.registro

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

/**
 * ViewModel de la pantalla de registro. Guarda el [RegistroUserState] y lo actualiza cada
 * vez que el usuario modifica un campo.
 */
class RegistroUserViewModel : ViewModel() {

    /**
     * Estado actual del formulario. Como es un `mutableStateOf`, Compose vuelve a dibujar la
     * pantalla cuando cambia. Se puede leer desde afuera, pero solo se modifica desde el
     * ViewModel (`private set`).
     */
    var state by mutableStateOf(RegistroUserState())
        private set

    /**
     * Actualiza el nombre.
     *
     * @param nuevoNombre nombre escrito por el usuario.
     */
    fun onNombreChanged(nuevoNombre: String){
        state = state.copy(nombre = nuevoNombre)
    }
    /**
     * Actualiza los apellidos.
     *
     * @param nuevoApellido apellidos escritos por el usuario.
     */
    fun onApellidoChanged(nuevoApellido: String){
        state = state.copy(apellidos = nuevoApellido)
    }
    /**
     * Actualiza el email.
     *
     * @param nuevoEmail email escrito por el usuario.
     */
    fun onEmailChanged(nuevoEmail: String){
        state = state.copy(email = nuevoEmail)
    }
    /**
     * Actualiza la contraseña.
     *
     * @param nuevaPassword contraseña escrita por el usuario.
     */
    fun onContraseñaChanged(nuevaPassword: String){
        state = state.copy(password = nuevaPassword)
    }
    /**
     * Actualiza la fecha de nacimiento.
     *
     * @param nuevaFecha fecha elegida en el calendario.
     */
    fun onFechaChanged(nuevaFecha: String){
        state = state.copy(fechaNacimiento = nuevaFecha)
    }
    /**
     * Actualiza el sexo seleccionado.
     *
     * @param nuevoSexo opción que tocó el usuario.
     */
    fun onSexoChanged(nuevoSexo: String){
        state = state.copy(sexoSeleccionado = nuevoSexo)
    }
    /**
     * Actualiza el objetivo seleccionado.
     *
     * @param nuevoObjetivos objetivo elegido en el desplegable.
     */
    fun onObjetivoChanged(nuevoObjetivos: String){
        state = state.copy(objetivoSeleccionado = nuevoObjetivos)
    }
    /**
     * Activa o desactiva los recordatorios.
     *
     * @param nuevaNotificacion nuevo valor del switch.
     */
    fun onNotificacionesChanged(nuevaNotificacion: Boolean){
        state = state.copy(notificaciones = nuevaNotificacion)
    }
}