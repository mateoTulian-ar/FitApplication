package com.example.fitfood.ui.registro.components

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.domain.model.Sexo

/**
 * Fila de chips para elegir el sexo. Solo puede haber uno seleccionado, que se pinta con el
 * color principal y lleva un tilde a la izquierda.
 *
 * @param modifier modificador opcional.
 * @param opcionesSexo opciones que se muestran, una por chip.
 * @param sexoSeleccionado opción que está marcada en este momento.
 * @param onSexoChange se llama con la opción que tocó el usuario.
 */
@Composable
fun ElegirSexo(
    modifier: Modifier = Modifier,
    opcionesSexo: List<Sexo>,
    sexoSeleccionado: Sexo,
    onSexoChange: (Sexo) -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        opcionesSexo.forEach {
            FilterChip(
                shape = RoundedCornerShape(8.dp),
                onClick = { onSexoChange(it) },
                selected = sexoSeleccionado == it,
                label = { Text(textoSexo(it)) },

                leadingIcon = if (sexoSeleccionado == it) {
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
                    selected = sexoSeleccionado == it,
                    borderColor = MaterialTheme.colorScheme.outline,
                    selectedBorderColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    }
}


/**
 * Pasa el sexo a un texto legible, para no mostrar el nombre del enum (por ejemplo "HOMBRE").
 *
 * @param sexo opción de sexo.
 * @return el texto que se muestra al usuario.
 */
fun textoSexo(sexo: Sexo): String = when (sexo) {
    Sexo.HOMBRE -> "Hombre"
    Sexo.MUJER -> "Mujer"
    Sexo.OTRO -> "Otro"
}

/**
 * Preview del selector de sexo. Guarda la opción en un estado local para poder probar los clicks.
 */
@Preview(showBackground = true)
@Composable
fun PreviewElegirSexo() {
    var sexo by remember { mutableStateOf(Sexo.MUJER) }
    ElegirSexo(
        modifier = Modifier.padding(8.dp),
        opcionesSexo = Sexo.entries,
        sexoSeleccionado = sexo,
        onSexoChange = { sexo = it }
    )
}