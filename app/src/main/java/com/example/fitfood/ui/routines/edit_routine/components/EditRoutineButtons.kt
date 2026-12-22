package com.example.fitfood.ui.routines.edit_routine.components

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
 * @param onCancelClick acción del botón Cancelar.
 * @param onSaveClick acción del botón Guardar.
 */
@Composable
fun EditRoutineButtons(
    modifier: Modifier = Modifier,
    onCancelClick: () -> Unit,
    onSaveClick: () -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedButton(
            onClick = onCancelClick,
            modifier = Modifier
                .weight(1f)
                .height(48.dp)
        ) {
            Text("Cancelar")
        }
        Button(
            onClick = onSaveClick,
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
fun PreviewEditRoutineButtons() {
    FitFoodTheme {
        EditRoutineButtons(
            modifier = Modifier.padding(16.dp),
            onCancelClick = {},
            onSaveClick = {}
        )
    }
}
