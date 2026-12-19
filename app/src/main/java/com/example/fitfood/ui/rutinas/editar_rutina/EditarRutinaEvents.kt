package com.example.fitfood.ui.rutinas.editar_rutina

/**
 * Eventos que puede disparar el usuario en la pantalla de editar rutina.
 *
 * @property onNivelChange el usuario eligió otro nivel.
 * @property onObjetivoChange el usuario eligió otro objetivo.
 * @property onEjercicioClick el usuario tocó un ejercicio para marcarlo o desmarcarlo.
 */
data class EditarRutinaEvents(
    val onNivelChange: (String) -> Unit,
    val onObjetivoChange: (String) -> Unit,
    val onEjercicioClick: (String) -> Unit,
    val onActivdaChange: (Boolean) -> Unit
)
