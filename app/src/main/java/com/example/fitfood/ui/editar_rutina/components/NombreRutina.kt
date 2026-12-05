package com.example.fitfood.ui.editar_rutina.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.runtime.Composable
import com.example.fitfood.ui.base.components.CampoTexto

@Composable
fun CampoNombreRutina(
    nombre: String,
    onNombreChange: (String) -> Unit
) {
    CampoTexto(
        valor = nombre,
        onValorChange = onNombreChange,
        etiqueta = "Nombre de la rutina",
        icono = Icons.Default.FitnessCenter,
        placeholder = "Quema grasa full body"
    )
}