package com.example.fitfood.ui.base.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Campo de texto reutilizable con un icono a la izquierda. Lo usan tanto el registro como
 * editar rutina, así todos los campos de la app se ven iguales.
 *
 * @param value texto que muestra el campo.
 * @param onValueChange se llama con el texto nuevo cada vez que cambia.
 * @param label texto de la etiqueta flotante.
 * @param icon icono que aparece a la izquierda.
 * @param modifier modificador opcional.
 * @param placeholder texto de ejemplo que se ve mientras el campo está vacío.
 * @param keyboardType tipo de teclado que se abre (texto, email, números, etc.).
 * @param lines si es true el campo no permite saltos de línea.
 * @param linesMinimum alto mínimo del campo medido en líneas. Sirve para textos largos
 * como la descripción de una rutina.
 */
@Composable
fun TextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    keyboardType: KeyboardType = KeyboardType.Text,
    lines: Boolean = true,
    linesMinimum: Int = 1,
    errorText: String? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = "",
                tint = MaterialTheme.colorScheme.primary
            )
        },
        singleLine = lines,
        minLines = linesMinimum,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = modifier.fillMaxWidth(),
        isError = errorText != null,
        supportingText = { if (errorText != null) Text(errorText)}
    )
}

/**
 * Preview del campo de texto reutilizable con un icono y un valor de ejemplo.
 */
@Preview(showBackground = true)
@Composable
fun PreviewTextField() {
    FitFoodTheme {
        TextField(
            value = "Mateo",
            onValueChange = {},
            label = "Nombre",
            icon = Icons.Default.Person,
            modifier = Modifier.padding(16.dp),
            errorText = "Error"
        )
    }
}
