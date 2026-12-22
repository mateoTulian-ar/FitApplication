package com.example.fitfood.ui.routines.edit_routine.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.fitfood.ui.base.components.TextField
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Campo de texto para el nombre de la rutina, con el icono de una pesa.
 *
 * @param name nombre actual.
 * @param onNameChange se llama con el texto nuevo cada vez que cambia.
 */
@Composable
fun RoutineNameField(
    name: String,
    onNameChange: (String) -> Unit
) {
    TextField(
        value = name,
        onValueChange = onNameChange,
        label = "Nombre de la rutina",
        icon = Icons.Default.FitnessCenter,
        placeholder = "Quema grasa full body"
    )
}

/**
 * Preview del campo para el nombre de la rutina.
 */
@Preview(showBackground = true)
@Composable
fun PreviewRoutineNameField() {
    FitFoodTheme {
        RoutineNameField(
            name = "Quema grasa full body",
            onNameChange = {}
        )
    }
}
