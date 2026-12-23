package com.example.fitfood.ui.base.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Campo de texto para la contraseña. Oculta los caracteres con puntos, muestra un candado a
 * la izquierda y abre el teclado de tipo contraseña.
 *
 * @param value texto actual de la contraseña.
 * @param onValueChange se llama cada vez que el user escribe o borra algo.
 * @param modifier modificador opcional. El campo ocupa al completo el ancho de todas formas.
 */
@Composable
fun PasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    errorText: String? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(stringResource(R.string.label_text_contraseña)) },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        },
        visualTransformation = PasswordVisualTransformation(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        modifier = modifier.fillMaxWidth(),
        isError = errorText != null,
        supportingText = { if (errorText != null) Text(errorText) }
    )
}

/**
 * Preview del campo de contraseña con un valor de ejemplo (se ve oculto con puntos).
 */
@Preview(showBackground = true)
@Composable
fun PreviewPasswordField() {
    FitFoodTheme {
        PasswordField(
            value = "123456789",
            onValueChange = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
