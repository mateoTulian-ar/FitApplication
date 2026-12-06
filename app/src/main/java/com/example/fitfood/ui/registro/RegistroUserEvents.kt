package com.example.fitfood.ui.registro

/**
 * Junta todos los eventos que puede disparar el usuario en la pantalla de registro.
 *
 * Se arma en [RegistroUserScreen] conectando cada evento con su función del ViewModel. De
 * esta forma los componentes reciben solo funciones y no necesitan conocer el ViewModel.
 *
 * @property onNombreChange el usuario cambió el nombre.
 * @property onApellidoChange el usuario cambió los apellidos.
 * @property onEmailChange el usuario cambió el email.
 * @property onPasswordChange el usuario cambió la contraseña.
 * @property onFechaNacimientoChange el usuario eligió una fecha de nacimiento.
 * @property onSexoChange el usuario tocó una de las opciones de sexo.
 * @property onObjetivoChange el usuario eligió un objetivo del desplegable.
 * @property onNotificacionesChange el usuario activó o desactivó los recordatorios.
 */
data class RegistroUserEvents(
    val onNombreChange: (String) -> Unit,
    val onApellidoChange: (String) -> Unit,
    val onEmailChange: (String) -> Unit,
    val onPasswordChange: (String) -> Unit,
    val onFechaNacimientoChange: (String) -> Unit,
    val onSexoChange: (String) -> Unit,
    val onObjetivoChange: (String) -> Unit,
    val onNotificacionesChange: (Boolean) -> Unit
)