package com.example.fitfood.ui.routines.edit_routine.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.fitfood.ui.base.components.TextField
import com.example.fitfood.ui.theme.FitFoodTheme


/**
 * Campo para la descripción de la rutina. Tiene un alto mínimo de 3 líneas y permite saltos
 * de línea.
 *
 * @param description texto actual de la descripción.
 * @param onDescriptionChange se llama con el texto nuevo cada vez que cambia.
 */
@Composable
fun RoutineDescriptionField(
    description: String,
    onDescriptionChange: (String) -> Unit
) {
    TextField(
        value = description,
        onValueChange = onDescriptionChange,
        label = "Descripción",
        icon = Icons.Default.Description,
        placeholder = "Circuito de cuerpo completo con cardio final",
        lines = false,
        linesMinimum = 3
    )
}

/**
 * Preview del campo de descripción de la rutina.
 */
@Preview(showBackground = true)
@Composable
fun PreviewRoutineDescriptionField() {
    FitFoodTheme {
        RoutineDescriptionField(
            description = "Circuito de cuerpo completo con cardio final.",
            onDescriptionChange = {}
        )
    }
}
