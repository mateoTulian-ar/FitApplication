package com.example.fitfood.ui.rutinas.editar_rutina.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Fila con los botones Cancelar y Guardar. Cada uno ocupa la mitad del ancho.
 *
 * @param modifier modificador opcional.
 * @param onCancelarClick acción del botón Cancelar.
 * @param onGuardarClick acción del botón Guardar.
 */
@Composable
fun BotonesEditarRutina(
    modifier: Modifier = Modifier,
    onCancelarClick: () -> Unit,
    onGuardarClick: () -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedButton(
            onClick = onCancelarClick,
            modifier = Modifier
                .weight(1f)
                .height(48.dp)
        ) {
            Text("Cancelar")
        }
        Button(
            onClick = onGuardarClick,
            modifier = Modifier
                .weight(1f)
                .height(48.dp)
        ) {
            Text(stringResource(R.string.guardar_cambiosDeRutina))
        }
    }
}

/**
 * Preview de los botones Cancelar y Guardar.
 */
@Preview(showBackground = true)
@Composable
fun PreviewBotonesEditarRutina() {
    FitFoodTheme {
        BotonesEditarRutina(
            modifier = Modifier.padding(16.dp),
            onCancelarClick = {},
            onGuardarClick = {}
        )
    }
}
