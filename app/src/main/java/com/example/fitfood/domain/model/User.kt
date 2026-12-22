// domain/model/User.kt
package com.example.fitfood.domain.model

/**
 * User registrado en la app.
 *
 * @property id identificador único. Vale 0 hasta que el repositorio lo guarda.
 * @property name nombre del user.
 * @property surname apellidos del user.
 * @property email email con el que inicia sesión. No puede repetirse.
 * @property password contraseña.
 * @property dateOfBirth fecha de nacimiento en milisegundos.
 * @property sex sexo indicado en el registro.
 * @property objetive meta principal del user.
 * @property reminders si quiere recibir avisos para entrenar.
 */
data class User(
    val id: Int = 0,
    val name: String,
    val surname: String,
    val email: String,
    val password: String,
    val dateOfBirth: String,
    val sex: Sex,
    val objetive: Objetive,
    val reminders: Boolean
)


/** Sexo indicado por el user al registrarse. */
enum class Sex { HOMBRE, MUJER, OTRO }

/** Meta que persigue una rutina o un user. */
enum class Objetive { PERDER_PESO, GANAR_MUSCULO, MANTENER_PESO, MEJORAR_RESISTENCIA }