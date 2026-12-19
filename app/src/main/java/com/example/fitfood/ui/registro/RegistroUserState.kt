package com.example.fitfood.ui.registro

import com.example.fitfood.domain.error.rutina.RutinaError
import com.example.fitfood.domain.error.rutina.RutinaException
import com.example.fitfood.domain.model.Objetivo
import com.example.fitfood.domain.model.Sexo

/**
 * Estado de la pantalla de registro: guarda todo lo que el usuario fue completando en el
 * formulario.
 *
 * Es inmutable. Cada vez que cambia un dato, el ViewModel crea una copia nueva con `copy()`.
 *
 * @property nombre nombre del usuario.
 * @property apellidos apellidos del usuario.
 * @property email email con el que va a iniciar sesión.
 * @property password contraseña de la cuenta.
 * @property lookPassword si la contraseña se muestra en texto plano. Todavía no se usa
 * en la pantalla.
 * @property fechaNacimiento fecha de nacimiento con formato `dd/MM/yyyy`.
 * @property sexoSeleccionado opción de sexo elegida.
 * @property objetivoSeleccionado objetivo elegido.
 * @property notificaciones si el usuario quiere recibir recordatorios.
 */
data class RegistroUserState(
    val nombre: String = "",
    val nombreError: RutinaError = RutinaError.None,

    val apellidos: String = "",
    val apellidoError: RutinaError = RutinaError.None,

    val email: String = "",
    val emailError: RutinaError = RutinaError.None,

    val password: String = "",
    val lookPassword: Boolean = false,
    val fechaNacimiento: String = "",
    val sexoSeleccionado: Sexo = Sexo.OTRO,
    val objetivoSeleccionado: Objetivo = Objetivo.GANAR_MUSCULO,
    val notificaciones : Boolean = false,
    val saved: Boolean = false,
    val savedError: RutinaException? = null
)