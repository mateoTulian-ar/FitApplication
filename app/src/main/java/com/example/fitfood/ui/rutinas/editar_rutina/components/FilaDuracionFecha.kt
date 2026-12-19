package com.example.fitfood.ui.rutinas.editar_rutina.components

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
import com.example.fitfood.ui.base.components.CampoFecha
import com.example.fitfood.ui.base.components.CampoTexto
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Fila con dos campos a la par: la duración en minutos (abre el teclado numérico) y la fecha
 * de inicio de la rutina.
 *
 * @param duracion minutos que dura la rutina, como texto.
 * @param onDuracionChange se llama cuando cambian los minutos.
 * @param fechaInicio fecha de inicio con formato `dd/MM/yyyy`.
 * @param onFechaInicioChange se llama con la fecha elegida en el calendario.
 */
@Composable
fun FilaDuracionFecha(
    duracion: String,
    onDuracionChange: (String) -> Unit,
    fechaInicio: String,
    onFechaInicioChange: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        CampoTexto(
            valor = duracion,
            onValorChange = onDuracionChange,
            etiqueta = "Minutos",
            icono = Icons.Default.Timer,
            tipoTeclado = KeyboardType.Number,
            modifier = Modifier.weight(1f)
        )
        CampoFecha(
            valor = fechaInicio,
            onFechaSeleccionada = onFechaInicioChange,
            etiqueta = stringResource(R.string.text_fecha_inicio_editarRutina),
            modifier = Modifier.weight(1f)
        )
    }
}

/**
 * Preview de la fila con la duración y la fecha de inicio.
 */
@Preview(showBackground = true)
@Composable
fun PreviewFilaDuracionFecha() {
    FitFoodTheme {
        FilaDuracionFecha(
            duracion = "45",
            onDuracionChange = {},
            fechaInicio = "02/09/2026",
            onFechaInicioChange = {}
        )
    }
}
