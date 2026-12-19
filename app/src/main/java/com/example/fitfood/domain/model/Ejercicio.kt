// domain/model/Ejercicio.kt
package com.example.fitfood.domain.model

/**
 * Ejercicio del catálogo de la app.
 *
 * @property id identificador único del ejercicio.
 * @property nombre nombre que se muestra, por ejemplo "Sentadilla".
 * @property grupoMuscular zona principal que trabaja.
 */
data class Ejercicio(
    val id: Int,
    val nombre: String,
    val grupoMuscular: GrupoMuscular
)


/** Zona del cuerpo que trabaja principalmente un ejercicio. */
enum class GrupoMuscular { PECHO, ESPALDA, PIERNAS, HOMBROS, BRAZOS, CORE, CARDIO }