package com.example.fitfood.ui.rutinas.lista_rutinas

/**
 * Eventos de la pantalla de lista de rutinas.
 *
 * @property onActivaInactivaChanged se llama cuando una rutina pasa de activa a inactiva o al
 * revés. Todavía no está conectado a la pantalla.
 */
data class ListaRutinasEvents(
    val onActivaInactivaChanged: () -> Unit,
)