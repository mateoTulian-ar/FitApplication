package com.example.fitfood.ui.registro

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitfood.domain.error.rutina.RutinaError
import com.example.fitfood.domain.model.Objetivo
import com.example.fitfood.domain.model.Sexo
import com.example.fitfood.domain.model.Usuario
import com.example.fitfood.domain.repository.usuario.UsuarioRepository
import com.example.fitfood.domain.result.BaseResult
import com.example.fitfood.domain.validator.UserValidator
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch
import java.util.UUID

/**
 * ViewModel de la pantalla de registro. Guarda el [RegistroUserState] y lo actualiza cada
 * vez que el usuario modifica un campo.
 */
@HiltViewModel
class RegistroUserViewModel @Inject constructor(
    val validator: UserValidator,
    val repository: UsuarioRepository
) : ViewModel() {

    /**
     * Estado actual del formulario. Como es un `mutableStateOf`, Compose vuelve a dibujar la
     * pantalla cuando cambia. Se puede leer desde afuera, pero solo se modifica desde el
     * ViewModel (`private set`).
     */
    var uiState by mutableStateOf(RegistroUserState())
        private set

    /**
     * Actualiza el nombre.
     *
     * @param nuevoNombre nombre escrito por el usuario.
     */
    fun onNombreChanged(nuevoNombre: String) {
        uiState = uiState.copy(nombre = nuevoNombre)
    }

    /**
     * Actualiza los apellidos.
     *
     * @param nuevoApellido apellidos escritos por el usuario.
     */
    fun onApellidoChanged(nuevoApellido: String) {
        uiState = uiState.copy(apellidos = nuevoApellido)
    }

    /**
     * Actualiza el email.
     *
     * @param nuevoEmail email escrito por el usuario.
     */
    fun onEmailChanged(nuevoEmail: String) {
        uiState = uiState.copy(email = nuevoEmail)
    }

    /**
     * Actualiza la contraseña.
     *
     * @param nuevaPassword contraseña escrita por el usuario.
     */
    fun onPasswordChanged(nuevaPassword: String) {
        uiState = uiState.copy(password = nuevaPassword)
    }

    /**
     * Actualiza la fecha de nacimiento.
     *
     * @param nuevaFecha fecha elegida en el calendario.
     */
    fun onFechaChanged(nuevaFecha: String) {
        uiState = uiState.copy(fechaNacimiento = nuevaFecha)
    }

    /**
     * Actualiza el sexo seleccionado.
     *
     * @param nuevoSexo opción que tocó el usuario.
     */
    fun onSexoChanged(nuevoSexo: Sexo) {
        uiState = uiState.copy(sexoSeleccionado = nuevoSexo)
    }

    /**
     * Actualiza el objetivo seleccionado.
     *
     * @param nuevoObjetivos objetivo elegido en el desplegable.
     */
    fun onObjetivoChanged(nuevoObjetivos: Objetivo) {
        uiState = uiState.copy(objetivoSeleccionado = nuevoObjetivos)
    }

    /**
     * Activa o desactiva los recordatorios.
     *
     * @param nuevaNotificacion nuevo valor del switch.
     */
    fun onNotificacionesChanged(nuevaNotificacion: Boolean) {
        uiState = uiState.copy(notificaciones = nuevaNotificacion)
    }


    /**
     * Limpia los errores de validación. Se llama al cerrar el diálogo de error.
     */
    fun onDialogoErrorCerrado() {
        uiState = uiState.copy(
            nombreError = RutinaError.None,
            apellidoError = RutinaError.None,
            emailError = RutinaError.None
        )
    }

    fun saveUser() {
        val nombreValido = validator.nombreVacio(uiState.nombre)
        val apellidoValido = validator.apellidoVacio(uiState.apellidos)
        val emailValido = validator.emailInvalido(uiState.email)

        if (nombreValido != RutinaError.None || apellidoValido != RutinaError.None || emailValido != RutinaError.None) {
            uiState = uiState.copy(
                nombreError = nombreValido,
                apellidoError = apellidoValido,
                emailError = emailValido
            )
            return
        }
        val usuario = Usuario(
            id = 1,
            nombre = uiState.nombre,
            apellidos = uiState.apellidos,
            email = uiState.email,
            password = uiState.password,
            fechaNacimiento = uiState.fechaNacimiento,
            sexo = uiState.sexoSeleccionado,
            objetivo = uiState.objetivoSeleccionado,
            recordatorios = uiState.notificaciones
        )

        viewModelScope.launch {
            val result = repository.insert(usuario)
            uiState = when (result) {
                is BaseResult.Success -> uiState.copy(saved = true)
                is BaseResult.Error -> uiState.copy(savedError = result.exception)
            }
        }
    }
}