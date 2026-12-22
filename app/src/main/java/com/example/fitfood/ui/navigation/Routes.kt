package com.example.fitfood.ui.navigation

/**
 * Rutas de navegación de la app.
 *
 * Están guardadas como constantes para no escribir los strings a mano en cada
 * `navigate()` y evitar errores de tipeo.
 */
object Routes {
    const val HOME = "home"
    const val REGISTER = "register"
    const val LIST = "list"
    const val ROUTINE_ID_ARG = "routineId"
    const val EDIT = "edit/{$ROUTINE_ID_ARG}"

    fun edit(id: Int) = "edit/$id"
}