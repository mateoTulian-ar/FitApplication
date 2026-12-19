package com.example.fitfood.ui.rutinas.editar_rutina.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Recuadro con un icono, un título, un subtítulo y un switch a la derecha. En editar rutina
 * se usa para marcar si la rutina está activa.
 *
 * @param modifier modificador opcional.
 * @param titulo texto principal.
 * @param subtitulo texto de ayuda que va debajo del título.
 * @param activado si el switch está prendido.
 * @param onActivadoChange se llama con el valor nuevo al tocar el switch.
 */
@Composable
fun FilaSwitch(
    modifier: Modifier = Modifier,
    titulo: String,
    subtitulo: String,
    activado: Boolean,
    onActivadoChange: (Boolean) -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(text = titulo, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = subtitulo,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = activado,
            onCheckedChange = { onActivadoChange(it) }
        )
    }
}

/**
 * Preview del recuadro con switch, usado para marcar la rutina como activa.
 */
@Preview(showBackground = true)
@Composable
fun PreviewFilaSwitch() {
    FitFoodTheme {
        FilaSwitch(
            modifier = Modifier.padding(16.dp),
            titulo = "Rutina activa",
            subtitulo = "Aparece en tu plan semanal",
            activado = true,
            onActivadoChange = {}
        )
    }
}
