package com.example.fitfood.ui.editar_rutina

data class EditarRutinaEvents(
    val onNivelChange: (String) -> Unit,
    val onObjetivoChange: (String) -> Unit,
    val onEjercicioClick: (String) -> Unit
)
