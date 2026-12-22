package com.example.fitfood.ui.routines.edit_routine.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Timer
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.base.components.DateField
import com.example.fitfood.ui.base.components.TextField
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Fila con dos campos a la par: la duración en minutos (abre el teclado numérico) y la fecha
 * de inicio de la rutina.
 *
 * @param duration minutos que dura la rutina, como texto.
 * @param onDurationChange se llama cuando cambian los minutos.
 * @param startDate fecha de inicio con formato `dd/MM/yyyy`.
 * @param onStartDateChange se llama con la fecha elegida en el calendario.
 */
@Composable
fun DurationDateRow(
    duration: String,
    onDurationChange: (String) -> Unit,
    startDate: String,
    onStartDateChange: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextField(
            value = duration,
            onValueChange = onDurationChange,
            label = "Minutos",
            icon = Icons.Default.Timer,
            keyboardType = KeyboardType.Number,
            modifier = Modifier.weight(1f)
        )
        DateField(
            value = startDate,
            onDateSelected = onStartDateChange,
            label = stringResource(R.string.text_fecha_inicio_editarRutina),
            modifier = Modifier.weight(1f)
        )
    }
}

/**
 * Preview de la fila con la duración y la fecha de inicio.
 */
@Preview(showBackground = true)
@Composable
fun PreviewDurationDateRow() {
    FitFoodTheme {
        DurationDateRow(
            duration = "45",
            onDurationChange = {},
            startDate = "02/09/2026",
            onStartDateChange = {}
        )
    }
}
