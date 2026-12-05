package com.example.fitfood.ui.editar_rutina

data class EditarRutinaState(
    val nombreRutina: String = "",
    val objetivoSeleccionado: String = "",
    val nivelSeleccionado: String = "",
    val ejerciciosSeleccionados: List<String> = emptyList()
)
