package com.example.fitfood.ui.routines.list_routines

/**
 * Eventos de la pantalla de lista de rutinas.
 *
 * @property onActiveChanged se llama cuando una rutina pasa de activa a inactiva o al
 * revés. Todavía no está conectado a la pantalla.
 */
data class ListRoutinesEvents(
    val onActiveChanged: () -> Unit,
)