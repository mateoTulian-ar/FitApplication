package com.example.fitfood.ui.rutinas.editar_rutina.components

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
 * @param opcionesNivel niveles que se muestran, uno por chip.
 * @param nivelSeleccionado nivel marcado en este momento.
 * @param onNivelChange se llama con el nivel que tocó el usuario.
 */
@Composable
fun ElegirNivel(
    modifier: Modifier = Modifier,
    opcionesNivel: List<String>,
    nivelSeleccionado: String,
    onNivelChange: (String) -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        opcionesNivel.forEach {
            FilterChip(
                shape = RoundedCornerShape(8.dp),
                onClick = { onNivelChange(it) },
                selected = nivelSeleccionado == it,
                label = { Text(it) },

                leadingIcon = if (nivelSeleccionado == it) {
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
                    selected = nivelSeleccionado == it,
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
fun PreviewElegirNivel() {
    FitFoodTheme {
        ElegirNivel(
            modifier = Modifier.padding(16.dp),
            opcionesNivel = listOf("Principiante", "Intermedio", "Avanzado"),
            nivelSeleccionado = "Intermedio",
            onNivelChange = {}
        )
    }
}
