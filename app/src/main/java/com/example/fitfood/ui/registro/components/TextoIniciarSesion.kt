package com.example.fitfood.ui.registro.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Fila centrada con el texto que pregunta si el usuario ya tiene cuenta y un botón para ir a
 * iniciar sesión.
 *
 * @param modifier modificador opcional.
 * @param onClick acción del botón "Inicia sesión".
 */
@Composable
fun TextoIniciarSesion(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.text_tienes_cuenta),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        TextButton(onClick = onClick) {
            Text("Inicia sesión")
        }
    }
}

/**
 * Preview de la fila "¿Ya tienes cuenta? Inicia sesión".
 */
@Preview(showBackground = true)
@Composable
fun PreviewTextoIniciarSesion() {
    FitFoodTheme {
        TextoIniciarSesion(onClick = {})
    }
}
