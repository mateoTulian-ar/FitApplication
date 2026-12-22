package com.example.fitfood.ui.routines.edit_routine.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Selector de ejercicios. Arriba muestra cuántos hay seleccionados y debajo una fila con
 * scroll horizontal ([LazyRow]) con un chip por ejercicio.
 *
 * @param modifier modificador opcional.
 * @param exerciseOptions todos los ejercicios que se pueden elegir.
 * @param selectedExercises ejercicios que eligió el user. Se usan para el contador.
 * @param onExerciseClick se llama con el ejercicio que se tocó.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectExercises(
    modifier: Modifier = Modifier,
    exerciseOptions: List<String>,
    selectedExercises: List<String>,
    onExerciseClick: (String) -> Unit
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Ejercicios", style = MaterialTheme.typography.titleSmall)
            Text(
                text = "${selectedExercises.size} seleccionados",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(exerciseOptions) {
                FilterChip(
                    shape = RoundedCornerShape(8.dp),
                    selected = selectedExercises.contains(it),
                    onClick = { onExerciseClick(it) },
                    label = { Text(it) },
                    leadingIcon = if (selectedExercises.contains(it)) {
                        { Icon(imageVector = Icons.Default.Done, contentDescription = null) }
                    } else null,
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                        selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary,
                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selectedExercises.contains(it),
                        borderColor = MaterialTheme.colorScheme.outline,
                        selectedBorderColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        }
    }
}

/**
 * Preview del selector de ejercicios con dos ejercicios seleccionados.
 */
@Preview(showBackground = true)
@Composable
fun PreviewSelectExercises() {
    FitFoodTheme {
        SelectExercises(
            modifier = Modifier.padding(16.dp),
            exerciseOptions = listOf("Sentadilla", "Flexiones", "Dominadas", "Zancadas"),
            selectedExercises = listOf("Sentadilla", "Flexiones"),
            onExerciseClick = {}
        )
    }
}
