package com.example.fitfood.ui.base.components

import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.theme.FitFoodTheme
import java.text.SimpleDateFormat
import java.util.Date

/**
 * Campo para elegir una fecha desde un calendario.
 *
 * El campo de texto está deshabilitado para que no se pueda escribir a mano. Al tocarlo se
 * abre un [DatePickerDialog] y, cuando el usuario confirma, la fecha se devuelve con el
 * formato `dd/MM/yyyy`.
 *
 * @param modifier modificador del contenedor del campo.
 * @param valor fecha que se muestra en el campo.
 * @param onFechaSeleccionada se llama con la fecha elegida, ya formateada como texto.
 * @param etiqueta texto de la etiqueta del campo. Si no se pasa, usa la de fecha de nacimiento.
 */
@SuppressLint("SimpleDateFormat")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CampoFecha(
    modifier: Modifier = Modifier,
    valor: String,
    onFechaSeleccionada: (String) -> Unit,
    etiqueta: String = stringResource(R.string.etiqueta_fecha_nacimiento)
) {
    var abierto by remember { mutableStateOf(false) }
    val estado = rememberDatePickerState()

    Box(
        modifier = modifier
            .clickable { abierto = true }
    ) {
        OutlinedTextField(
            value = valor,
            onValueChange = {},
            enabled = false,
            colors = OutlinedTextFieldDefaults.colors(
                disabledTextColor = MaterialTheme.colorScheme.onSurface,
                disabledBorderColor = MaterialTheme.colorScheme.outline,
                disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                disabledTrailingIconColor = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            label = { Text(etiqueta) },
            trailingIcon = {
                Icon(Icons.Default.DateRange, contentDescription = "Abrir calendario")
            },
            modifier = Modifier.fillMaxWidth()
        )
    }

    if (abierto) {
        DatePickerDialog(
            onDismissRequest = { abierto = false },
            confirmButton = {
                TextButton(onClick = {
                    // Acá obtuve ayuda de la ia porque no sabía como hacer para que se abra el DataPickcer
                    estado.selectedDateMillis?.let {
                        onFechaSeleccionada(SimpleDateFormat("dd/MM/yyyy").format(Date(it)))
                    }
                    abierto = false
                }) { Text(stringResource(R.string.text_confirmacion_datePicker)) }
            }
        ) {
            DatePicker(state = estado)
        }
    }
}

/**
 * Preview del campo de fecha con una fecha ya elegida.
 */
@Preview(showBackground = true)
@Composable
fun PreviewCampoFecha() {
    FitFoodTheme {
        CampoFecha(
            modifier = Modifier.padding(16.dp),
            valor = "15/03/2000",
            onFechaSeleccionada = {}
        )
    }
}
