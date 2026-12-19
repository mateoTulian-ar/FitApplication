package com.example.fitfood.ui.registro

import com.example.fitfood.domain.model.Objetivo
import com.example.fitfood.domain.model.Sexo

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
 * @property onCrearCuentaClick el usuario pulsó "Crear cuenta".
 * @property onCerrarDialogoError el usuario cerró el diálogo de errores.
 */
data class RegistroUserEvents(
    val onNombreChange: (String) -> Unit,
    val onApellidoChange: (String) -> Unit,
    val onEmailChange: (String) -> Unit,
    val onPasswordChange: (String) -> Unit,
    val onFechaNacimientoChange: (String) -> Unit,
    val onSexoChange: (Sexo) -> Unit,
    val onObjetivoChange: (Objetivo) -> Unit,
    val onNotificacionesChange: (Boolean) -> Unit,
    val onCrearCuentaClick: () -> Unit,
    val onCerrarDialogoError: () -> Unit
)