package com.example.fitfood.ui.navigation

/**
 * Rutas de navegación de la app.
 *
 * Están guardadas como constantes para no escribir los strings a mano en cada
 * `navigate()` y evitar errores de tipeo.
 */
object Routes {
    const val HOME = "home"
    const val REGISTRO = "registro"
    const val LIST = "list"
    const val ARGUMENTO_RUTINA_ID = "rutinaId"
    const val EDIT = "edit/{$ARGUMENTO_RUTINA_ID}"

    fun editar(id: Int) = "edit/$id"
}