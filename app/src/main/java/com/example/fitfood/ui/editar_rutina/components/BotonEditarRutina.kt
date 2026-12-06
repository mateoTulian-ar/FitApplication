package com.example.fitfood.ui.editar_rutina.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.fitfood.R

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