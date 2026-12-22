// domain/model/Exercise.kt
package com.example.fitfood.domain.model

/**
 * Ejercicio del catálogo de la app.
 *
 * @property id identificador único del ejercicio.
 * @property name nombre que se muestra, por ejemplo "Sentadilla".
 * @property muscleGroup zona principal que trabaja.
 */
data class Exercise(
    val id: Int,
    val name: String,
    val muscleGroup: MuscleGroup
)


/** Zona del cuerpo que trabaja principalmente un ejercicio. */
enum class MuscleGroup { PECHO, ESPALDA, PIERNAS, HOMBROS, BRAZOS, CORE, CARDIO }