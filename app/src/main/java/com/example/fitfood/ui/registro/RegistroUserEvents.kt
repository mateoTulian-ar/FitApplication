package com.example.fitfood.ui.registro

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