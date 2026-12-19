package com.example.fitfood.ui.rutinas.editar_rutina

/**
 * Estado de la pantalla de editar rutina.
 *
 * @property nombreRutina nombre de la rutina.
 * @property objetivoSeleccionado objetivo elegido en el desplegable.
 * @property nivelSeleccionado nivel elegido (principiante, intermedio o avanzado).
 * @property ejerciciosSeleccionados nombres de los ejercicios que forman la rutina.
 */
data class EditarRutinaState(
    val nombreRutina: String = "",
    val objetivoSeleccionado: String = "",
    val nivelSeleccionado: String = "",
    val ejerciciosSeleccionados: List<String> = emptyList(),
    val rutinaActivada: Boolean = false
)
