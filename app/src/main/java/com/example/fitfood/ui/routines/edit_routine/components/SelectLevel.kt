package com.example.fitfood.ui.routines.edit_routine.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Fila de chips para elegir el nivel de la rutina. Funciona igual que el selector de sexo
 * del registro: solo uno puede estar marcado y lleva una tilde.
 *
 * @param modifier modificador opcional.
 * @param levelOptions niveles que se muestran, uno por chip.
 * @param selectedLevel nivel marcado en este momento.
 * @param onLevelChange se llama con el nivel que tocó el user.
 */
@Composable
fun SelectLevel(
    modifier: Modifier = Modifier,
    levelOptions: List<String>,
    selectedLevel: String,
    onLevelChange: (String) -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        levelOptions.forEach {
            FilterChip(
                shape = RoundedCornerShape(8.dp),
                onClick = { onLevelChange(it) },
                selected = selectedLevel == it,
                label = { Text(it) },

                leadingIcon = if (selectedLevel == it) {
                    {
                        Icon(
                            imageVector = Icons.Default.Done,
                            contentDescription = stringResource(R.string.iconoListoSexo)
                        )
                    }
                } else null,
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                    selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = selectedLevel == it,
                    borderColor = MaterialTheme.colorScheme.outline,
                    selectedBorderColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    }
}

/**
 * Preview del selector de nivel con "Intermedio" marcado.
 */
@Preview(showBackground = true)
@Composable
fun PreviewSelectLevel() {
    FitFoodTheme {
        SelectLevel(
            modifier = Modifier.padding(16.dp),
            levelOptions = listOf("Principiante", "Intermedio", "Avanzado"),
            selectedLevel = "Intermedio",
            onLevelChange = {}
        )
    }
}
