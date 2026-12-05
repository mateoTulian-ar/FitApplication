package com.example.fitfood.ui.lista_rutinas

import androidx.compose.ui.graphics.vector.ImageVector

data class Rutina(
    val id: Int,
    val icono: ImageVector,
    val nombre: String,
    val nivel: String,
    val duracion: String,
    val numeroEjercicios: String,
    val objetivo: String,
    val activa: Boolean
)