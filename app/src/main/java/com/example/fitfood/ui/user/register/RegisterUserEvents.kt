package com.example.fitfood.ui.user.register

import com.example.fitfood.domain.model.Objetive
import com.example.fitfood.domain.model.Sex

/**
 * Junta todos los eventos que puede disparar el user en la pantalla de registro.
 *
 * Se arma en [RegisterUserScreen] conectando cada evento con su función del ViewModel. De
 * esta forma los componentes reciben solo funciones y no necesitan conocer el ViewModel.
 *
 * @property onNameChange el user cambió el nombre.
 * @property onSurnameChange el user cambió los apellidos.
 * @property onEmailChange el user cambió el email.
 * @property onPasswordChange el user cambió la contraseña.
 * @property onDateOfBirthChange el user eligió una fecha de nacimiento.
 * @property onSexChange el user tocó una de las opciones de sexo.
 * @property onObjetiveChange el user eligió un objetivo del desplegable.
 * @property onNotificationsChange el user activó o desactivó los recordatorios.
 * @property onCreateAccountClick el user pulsó "Crear cuenta".
 * @property onCloseErrorDialog el user cerró el diálogo de errores.
 */
data class RegisterUserEvents(
    val onNameChange: (String) -> Unit,
    val onSurnameChange: (String) -> Unit,
    val onEmailChange: (String) -> Unit,
    val onPasswordChange: (String) -> Unit,
    val onDateOfBirthChange: (String) -> Unit,
    val onSexChange: (Sex) -> Unit,
    val onObjetiveChange: (Objetive) -> Unit,
    val onNotificationsChange: (Boolean) -> Unit,
    val onCreateAccountClick: () -> Unit,
    val onCloseErrorDialog: () -> Unit
)