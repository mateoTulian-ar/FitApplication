package com.example.fitfood.ui.user.register.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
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
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Desplegable para elegir el objetivo. El campo es de solo lectura: al tocarlo se abre el
 * menú con las opciones y, cuando se elige una, se cierra. Se usa en el registro y también en
 * editar rutina.
 *
 * @param modifier modificador opcional.
 * @param objetiveOptions opciones que aparecen en el menú.
 * @param selectedObjetive objetivo que se muestra en el campo.
 * @param onObjetiveChange se llama con la opción elegida.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectObjetive(
    modifier: Modifier = Modifier,
    objetiveOptions: List<String>,
    selectedObjetive: String,
    onObjetiveChange: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier.padding(horizontal = 16.dp)
    ) {
        OutlinedTextField(
            value = selectedObjetive,
            onValueChange = {},
            readOnly = true,
            label = { Text(stringResource(R.string.text_objetivo)) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Flag,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            objetiveOptions.forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        onObjetiveChange(it)
                        expanded = false
                    }
                )
            }
        }
    }
}

/**
 * Preview del desplegable de objetivo con una opción ya elegida.
 */
@Preview(showBackground = true)
@Composable
fun PreviewSelectObjetive() {
    FitFoodTheme {
        SelectObjetive(
            objetiveOptions = listOf("Perder peso", "Ganar musculatura", "Ganar peso"),
            selectedObjetive = "Perder peso",
            onObjetiveChange = {}
        )
    }
}
