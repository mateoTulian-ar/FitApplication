package com.example.fitfood.ui.lista_rutinas

import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Datos de una rutina tal como se muestran en la lista.
 *
 * @property id identificador de la rutina.
 * @property icono icono que representa el tipo de rutina.
 * @property nombre nombre de la rutina.
 * @property nivel nivel (principiante, intermedio o avanzado).
 * @property duracion duración ya formateada, por ejemplo "45 min".
 * @property numeroEjercicios cantidad de ejercicios ya formateada, por ejemplo "4 ejercicios".
 * @property objetivo objetivo de la rutina. También define el color de la tarjeta.
 * @property activa si la rutina está activa en el plan del usuario.
 */
data class Rutina(
    val id: Int,
    val icono: ImageVector,
    val nombre: String,
    val nivel: String,
    val duracion: String,
    val numeroEjercicios: String,
    val objetivo: String,
    val activa: Boolean
)