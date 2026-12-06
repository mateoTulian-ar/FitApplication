package com.example.fitfood.ui.registro

/**
 * Estado de la pantalla de registro: guarda todo lo que el usuario fue completando en el
 * formulario.
 *
 * Es inmutable. Cada vez que cambia un dato, el ViewModel crea una copia nueva con `copy()`.
 *
 * @property nombre nombre del usuario.
 * @property apellidos apellidos del usuario.
 * @property email email con el que va a iniciar sesión.
 * @property password contraseña de la cuenta.
 * @property lookPassword si la contraseña se muestra en texto plano. Todavía no se usa
 * en la pantalla.
 * @property fechaNacimiento fecha de nacimiento con formato `dd/MM/yyyy`.
 * @property sexoSeleccionado opción de sexo elegida.
 * @property objetivoSeleccionado objetivo elegido.
 * @property notificaciones si el usuario quiere recibir recordatorios.
 */
data class RegistroUserState(
    val nombre: String = "",
    val apellidos: String = "",
    val email: String = "",
    val password: String = "",
    val lookPassword: Boolean = false,
    val fechaNacimiento: String = "",
    val sexoSeleccionado: String = "",
    val objetivoSeleccionado: String = "",
    val notificaciones : Boolean = false
)