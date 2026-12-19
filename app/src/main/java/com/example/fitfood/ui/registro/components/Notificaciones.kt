package com.example.fitfood.ui.registro.components
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Recuadro con un switch para activar los recordatorios de entrenamientos y comidas.
 *
 * @param modifier modificador opcional.
 * @param activado si el switch está prendido.
 * @param onActivadoChange se llama con el valor nuevo cuando el usuario toca el switch.
 */
@Composable
fun Notificaciones(
    modifier: Modifier = Modifier,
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
            .padding(horizontal = 16.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Default.Notifications,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 12.dp)
        ) {
            Text(
                text = stringResource(R.string.text_recibir_recordatorios),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = stringResource(R.string.avisos_entrenos_comidas),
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
 * Preview del recuadro de notificaciones con el switch prendido.
 */
@Preview(showBackground = true)
@Composable
fun PreviewNotificaciones() {
    FitFoodTheme {
        Notificaciones(
            modifier = Modifier.padding(16.dp),
            activado = true,
            onActivadoChange = {}
        )
    }
}
