package com.example.fitfood.ui.rutinas.editar_rutina.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.fitfood.ui.base.components.CampoTexto
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Campo de texto para el nombre de la rutina, con el icono de una pesa.
 *
 * @param nombre nombre actual.
 * @param onNombreChange se llama con el texto nuevo cada vez que cambia.
 */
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

/**
 * Preview del campo para el nombre de la rutina.
 */
@Preview(showBackground = true)
@Composable
fun PreviewCampoNombreRutina() {
    FitFoodTheme {
        CampoNombreRutina(
            nombre = "Quema grasa full body",
            onNombreChange = {}
        )
    }
}
