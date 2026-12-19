package com.example.fitfood.ui.rutinas.editar_rutina.components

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
 * @param opcionesEjercicios todos los ejercicios que se pueden elegir.
 * @param ejerciciosSeleccionados ejercicios que eligió el usuario. Se usan para el contador.
 * @param onEjercicioClick se llama con el ejercicio que se tocó.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ElegirEjercicios(
    modifier: Modifier = Modifier,
    opcionesEjercicios: List<String>,
    ejerciciosSeleccionados: List<String>,
    onEjercicioClick: (String) -> Unit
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
                text = "${ejerciciosSeleccionados.size} seleccionados",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(opcionesEjercicios) {
                FilterChip(
                    shape = RoundedCornerShape(8.dp),
                    selected = ejerciciosSeleccionados.contains(it),
                    onClick = { onEjercicioClick(it) },
                    label = { Text(it) },
                    leadingIcon = if (opcionesEjercicios.contains(it)) {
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
                        selected = ejerciciosSeleccionados.contains(it),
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
fun PreviewElegirEjercicios() {
    FitFoodTheme {
        ElegirEjercicios(
            modifier = Modifier.padding(16.dp),
            opcionesEjercicios = listOf("Sentadilla", "Flexiones", "Dominadas", "Zancadas"),
            ejerciciosSeleccionados = listOf("Sentadilla", "Flexiones"),
            onEjercicioClick = {}
        )
    }
}
