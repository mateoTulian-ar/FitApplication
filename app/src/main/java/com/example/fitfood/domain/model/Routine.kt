// domain/model/Routine.kt
package com.example.fitfood.domain.model

/**
 * Rutina de entrenamiento del user. Es la entidad que se lista, crea, edita y borra.
 *
 * @property id identificador único. Vale 0 en una rutina nueva que todavía no se ha guardado;
 * el repositorio le asigna uno al darla de alta.
 * @property name nombre de la rutina.
 * @property description explicación breve de en qué consiste.
 * @property level dificultad de la rutina.
 * @property objetive meta que persigue. También decide su icono y su color en la lista.
 * @property durationMinutes duración aproximada en minutos.
 * @property startDate día en que el user empieza la rutina, en milisegundos
 * (el mismo formato que devuelve el DatePicker).
 * @property active si la rutina forma parte del plan actual del user.
 * @property exercises ejercicios que forman la rutina.
 */
data class Routine(
    val id: Int = 0,
    val name: String,
    val description: String,
    val level: Level,
    val objetive: Objetive,
    val durationMinutes: Int,
    val startDate: String,
    val active: Boolean,
    val exercises: List<Exercise>
)


/** Dificultad de una rutina. */
enum class Level { PRINCIPIANTE, INTERMEDIO, AVANZADO }