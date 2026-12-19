package com.example.fitfood.ui.rutinas.editar_rutina.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.fitfood.ui.base.components.CampoTexto
import com.example.fitfood.ui.theme.FitFoodTheme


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

/**
 * Preview del campo de descripción de la rutina.
 */
@Preview(showBackground = true)
@Composable
fun PreviewCampoDescripcionRutina() {
    FitFoodTheme {
        CampoDescripcionRutina(
            descripcion = "Circuito de cuerpo completo con cardio final.",
            onDescripcionChange = {}
        )
    }
}
