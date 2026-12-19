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
 * @param valor texto que muestra el campo.
 * @param onValorChange se llama con el texto nuevo cada vez que cambia.
 * @param etiqueta texto de la etiqueta flotante.
 * @param icono icono que aparece a la izquierda.
 * @param modifier modificador opcional.
 * @param placeholder texto de ejemplo que se ve mientras el campo está vacío.
 * @param tipoTeclado tipo de teclado que se abre (texto, email, números, etc.).
 * @param unaLineaSolo si es true el campo no permite saltos de línea.
 * @param minimoDeLineas alto mínimo del campo medido en líneas. Sirve para textos largos
 * como la descripción de una rutina.
 */
@Composable
fun CampoTexto(
    valor: String,
    onValorChange: (String) -> Unit,
    etiqueta: String,
    icono: ImageVector,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    tipoTeclado: KeyboardType = KeyboardType.Text,
    unaLineaSolo: Boolean = true,
    minimoDeLineas: Int = 1
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onValorChange,
        label = { Text(etiqueta) },
        placeholder = { Text(placeholder) },
        leadingIcon = {
            Icon(
                imageVector = icono,
                contentDescription = "",
                tint = MaterialTheme.colorScheme.primary
            )
        },
        singleLine = unaLineaSolo,
        minLines = minimoDeLineas,
        keyboardOptions = KeyboardOptions(keyboardType = tipoTeclado),
        modifier = modifier.fillMaxWidth()
    )
}

/**
 * Preview del campo de texto reutilizable con un icono y un valor de ejemplo.
 */
@Preview(showBackground = true)
@Composable
fun PreviewCampoTexto() {
    FitFoodTheme {
        CampoTexto(
            valor = "Mateo",
            onValorChange = {},
            etiqueta = "Nombre",
            icono = Icons.Default.Person,
            modifier = Modifier.padding(16.dp)
        )
    }
}
