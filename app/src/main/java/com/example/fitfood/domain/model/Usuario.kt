// domain/model/Usuario.kt
package com.example.fitfood.domain.model

/**
 * Usuario registrado en la app.
 *
 * @property id identificador único. Vale 0 hasta que el repositorio lo guarda.
 * @property nombre nombre del usuario.
 * @property apellidos apellidos del usuario.
 * @property email email con el que inicia sesión. No puede repetirse.
 * @property password contraseña.
 * @property fechaNacimiento fecha de nacimiento en milisegundos.
 * @property sexo sexo indicado en el registro.
 * @property objetivo meta principal del usuario.
 * @property recordatorios si quiere recibir avisos para entrenar.
 */
data class Usuario(
    val id: Int = 0,
    val nombre: String,
    val apellidos: String,
    val email: String,
    val password: String,
    val fechaNacimiento: String,
    val sexo: Sexo,
    val objetivo: Objetivo,
    val recordatorios: Boolean
)


/** Sexo indicado por el usuario al registrarse. */
enum class Sexo { HOMBRE, MUJER, OTRO }

/** Meta que persigue una rutina o un usuario. */
enum class Objetivo { PERDER_PESO, GANAR_MUSCULO, MANTENER_PESO, MEJORAR_RESISTENCIA }