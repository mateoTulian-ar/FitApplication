package com.example.fitfood.ui.user.register.components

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
import com.example.fitfood.domain.model.Sex

/**
 * Fila de chips para elegir el sexo. Solo puede haber uno seleccionado, que se pinta con el
 * color principal y lleva un tilde a la izquierda.
 *
 * @param modifier modificador opcional.
 * @param sexOptions opciones que se muestran, una por chip.
 * @param selectedSex opción que está marcada en este momento.
 * @param onSexChange se llama con la opción que tocó el user.
 */
@Composable
fun SelectSex(
    modifier: Modifier = Modifier,
    sexOptions: List<Sex>,
    selectedSex: Sex,
    onSexChange: (Sex) -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        sexOptions.forEach {
            FilterChip(
                shape = RoundedCornerShape(8.dp),
                onClick = { onSexChange(it) },
                selected = selectedSex == it,
                label = { Text(sexText(it)) },

                leadingIcon = if (selectedSex == it) {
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
                    selected = selectedSex == it,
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
 * @param sex opción de sexo.
 * @return el texto que se muestra al user.
 */
fun sexText(sex: Sex): String = when (sex) {
    Sex.HOMBRE -> "Hombre"
    Sex.MUJER -> "Mujer"
    Sex.OTRO -> "Otro"
}

/**
 * Preview del selector de sexo. Guarda la opción en un estado local para poder probar los clicks.
 */
@Preview(showBackground = true)
@Composable
fun PreviewSelectSex() {
    var sex by remember { mutableStateOf(Sex.MUJER) }
    SelectSex(
        modifier = Modifier.padding(8.dp),
        sexOptions = Sex.entries,
        selectedSex = sex,
        onSexChange = { sex = it }
    )
}