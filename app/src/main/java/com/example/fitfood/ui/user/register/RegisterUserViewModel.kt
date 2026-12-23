package com.example.fitfood.ui.user.register

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitfood.domain.error.password.PasswordError
import com.example.fitfood.domain.error.user.UserError
import com.example.fitfood.domain.model.Objetive
import com.example.fitfood.domain.model.Sex
import com.example.fitfood.domain.model.User
import com.example.fitfood.domain.repository.user.UserRepository
import com.example.fitfood.domain.result.BaseResult
import com.example.fitfood.domain.validator.user.UserValidator
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

/**
 * ViewModel de la pantalla de registro. Guarda el [RegisterUserState] y lo actualiza cada
 * vez que el user modifica un campo.
 */
@HiltViewModel
class RegisterUserViewModel @Inject constructor(
    val validator: UserValidator,
    val repository: UserRepository
) : ViewModel() {

    /**
     * Estado actual del formulario. Como es un `mutableStateOf`, Compose vuelve a dibujar la
     * pantalla cuando cambia. Se puede leer desde afuera, pero solo se modifica desde el
     * ViewModel (`private set`).
     */
    var uiState by mutableStateOf(RegisterUserState())
        private set

    /**
     * Actualiza el nombre.
     *
     * @param newName nombre escrito por el user.
     */
    fun onNameChanged(newName: String) {
        uiState = uiState.copy(name = newName)
    }

    /**
     * Actualiza los apellidos.
     *
     * @param newSurname apellidos escritos por el user.
     */
    fun onSurnameChanged(newSurname: String) {
        uiState = uiState.copy(surname = newSurname)
    }

    /**
     * Actualiza el email.
     *
     * @param newEmail email escrito por el user.
     */
    fun onEmailChanged(newEmail: String) {
        uiState = uiState.copy(email = newEmail)
    }

    /**
     * Actualiza la contraseña.
     *
     * @param newPassword contraseña escrita por el user.
     */
    fun onPasswordChanged(newPassword: String) {
        uiState = uiState.copy(password = newPassword)
    }

    /**
     * Actualiza la fecha de nacimiento.
     *
     * @param newDate fecha elegida en el calendario.
     */
    fun onDateOfBirthChanged(newDate: String) {
        uiState = uiState.copy(dateOfBirth = newDate)
    }

    /**
     * Actualiza el sexo seleccionado.
     *
     * @param newSex opción que tocó el user.
     */
    fun onSexChanged(newSex: Sex) {
        uiState = uiState.copy(selectedSex = newSex)
    }

    /**
     * Actualiza el objetivo seleccionado.
     *
     * @param newObjetive objetivo elegido en el desplegable.
     */
    fun onObjetiveChanged(newObjetive: Objetive) {
        uiState = uiState.copy(selectedObjetive = newObjetive)
    }

    /**
     * Activa o desactiva los recordatorios.
     *
     * @param newNotifications nuevo valor del switch.
     */
    fun onNotificationsChanged(newNotifications: Boolean) {
        uiState = uiState.copy(notifications = newNotifications)
    }


    /**
     * Limpia los errores de validación. Se llama al cerrar el diálogo de error.
     */
    fun onErrorDialogClosed() {
        uiState = uiState.copy(
            showDialog = false
        )
    }

    fun saveUser() {
        clearErrors()
        val nameValidation = validator.emptyName(uiState.name)
        val surnameValidation = validator.emptySurname(uiState.surname)
        val emailValidation = validator.invalidEmail(uiState.email)
        val passwordValidation = validator.invalidPassword(uiState.password)

        if (nameValidation != UserError.None || surnameValidation != UserError.None || emailValidation != UserError.None || passwordValidation != PasswordError.None) {
            uiState = uiState.copy(
                nameError = nameValidation,
                surnameError = surnameValidation,
                emailError = emailValidation,
                passwordError = passwordValidation,
                showDialog = true
            )
            return
        }
        val user = User(
            id = 1,
            name = uiState.name,
            surname = uiState.surname,
            email = uiState.email,
            password = uiState.password,
            dateOfBirth = uiState.dateOfBirth,
            sex = uiState.selectedSex,
            objetive = uiState.selectedObjetive,
            reminders = uiState.notifications
        )

        viewModelScope.launch {
            val result = repository.insert(user)
            uiState = when (result) {
                is BaseResult.Success -> uiState.copy(saved = true)
                is BaseResult.Error -> uiState.copy(savedError = result.exception)
            }
        }
    }

    fun clearErrors() {
        uiState = uiState.copy(
            nameError = UserError.None,
            surnameError = UserError.None,
            emailError = UserError.None,
            passwordError = PasswordError.None
        )
    }
}