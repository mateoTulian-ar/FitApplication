// domain/model/Rutina.kt
package com.example.fitfood.domain.model

/**
 * Rutina de entrenamiento del usuario. Es la entidad que se lista, crea, edita y borra.
 *
 * @property id identificador único. Vale 0 en una rutina nueva que todavía no se ha guardado;
 * el repositorio le asigna uno al darla de alta.
 * @property nombre nombre de la rutina.
 * @property descripcion explicación breve de en qué consiste.
 * @property nivel dificultad de la rutina.
 * @property objetivo meta que persigue. También decide su icono y su color en la lista.
 * @property duracionMinutos duración aproximada en minutos.
 * @property fechaInicio día en que el usuario empieza la rutina, en milisegundos
 * (el mismo formato que devuelve el DatePicker).
 * @property activa si la rutina forma parte del plan actual del usuario.
 * @property ejercicios ejercicios que forman la rutina.
 */
data class Rutina(
    val id: Int = 0,
    val nombre: String,
    val descripcion: String,
    val nivel: Nivel,
    val objetivo: Objetivo,
    val duracionMinutos: Int,
    val fechaInicio: String,
    val activa: Boolean,
    val ejercicios: List<Ejercicio>
)


/** Dificultad de una rutina. */
enum class Nivel { PRINCIPIANTE, INTERMEDIO, AVANZADO }