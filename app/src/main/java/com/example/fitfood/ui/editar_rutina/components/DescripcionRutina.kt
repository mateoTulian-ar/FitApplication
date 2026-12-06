package com.example.fitfood.ui.editar_rutina.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.runtime.Composable
import com.example.fitfood.ui.base.components.CampoTexto


/**
 * Campo para la descripción de la rutina. Tiene un alto mínimo de 3 líneas y permite saltos
 * de línea.
 *
 * @param descripcion texto actual de la descripción.
 * @param onDescripcionChange se llama con el texto nuevo cada vez que cambia.
 */
@Composable
fun CampoDescripcionRutina(
    descripcion: String,
    onDescripcionChange: (String) -> Unit
) {
    CampoTexto(
        valor = descripcion,
        onValorChange = onDescripcionChange,
        etiqueta = "Descripción",
        icono = Icons.Default.Description,
        placeholder = "Circuito de cuerpo completo con cardio final",
        unaLineaSolo = false,
        minimoDeLineas = 3
    )
}