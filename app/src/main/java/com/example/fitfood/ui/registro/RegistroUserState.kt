package com.example.fitfood.ui.registro

data class RegistroUserState(
    val nombre: String = "",
    val apellidos: String = "",
    val email: String = "",
    val contraseña: String = "",
    val contraseñaVisible: Boolean = false,
    val fechaNacimiento: String = "",
    val sexoSeleccionado: String = "",
    val objetivoSeleccionado: String = "",
    val notificaciones : Boolean = false
)