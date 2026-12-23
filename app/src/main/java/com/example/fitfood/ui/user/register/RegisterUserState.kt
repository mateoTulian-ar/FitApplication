package com.example.fitfood.ui.user.register

import com.example.fitfood.domain.error.password.PasswordError
import com.example.fitfood.domain.error.user.UserError
import com.example.fitfood.domain.error.user.UserException
import com.example.fitfood.domain.model.Objetive
import com.example.fitfood.domain.model.Sex

/**
 * Estado de la pantalla de registro: guarda todo lo que el user fue completando en el
 * formulario.
 *
 * Es inmutable. Cada vez que cambia un dato, el ViewModel crea una copia nueva con `copy()`.
 *
 * @property name nombre del user.
 * @property surname apellidos del user.
 * @property email email con el que va a iniciar sesión.
 * @property password contraseña de la cuenta.
 * @property lookPassword si la contraseña se muestra en texto plano. Todavía no se usa
 * en la pantalla.
 * @property dateOfBirth fecha de nacimiento con formato `dd/MM/yyyy`.
 * @property selectedSex opción de sexo elegida.
 * @property selectedObjetive objetivo elegido.
 * @property notifications si el user quiere recibir recordatorios.
 */
data class RegisterUserState(
    val name: String = "",
    val nameError: UserError = UserError.None,

    val surname: String = "",
    val surnameError: UserError = UserError.None,

    val email: String = "",
    val emailError: UserError = UserError.None,

    val password: String = "",
    val passwordError: PasswordError = PasswordError.None,
    val lookPassword: Boolean = false,
    val dateOfBirth: String = "",
    val selectedSex: Sex = Sex.OTRO,
    val selectedObjetive: Objetive = Objetive.GANAR_MUSCULO,
    val notifications: Boolean = false,
    val saved: Boolean = false,
    val savedError: UserException? = null,
    val showDialog: Boolean = false
)