package com.example.fitfood.ui.user.register.components
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.theme.FitFoodTheme


/**
 * Botón principal del registro para crear la cuenta. Ocupa al completo el ancho y tiene los bordes
 * redondeados.
 *
 * @param modifier modificador opcional.
 * @param onClick acción que se ejecuta al tocarlo.
 */
@Composable
fun CreateAccountButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(26.dp),
        modifier = modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .height(52.dp)
    ) {
        Text(text = stringResource(R.string.text_crear_cuenta), style = MaterialTheme.typography.titleMedium)
    }
}

/**
 * Preview del botón de crear cuenta.
 */
@Preview(showBackground = true)
@Composable
fun PreviewCreateAccountButton() {
    FitFoodTheme {
        CreateAccountButton(onClick = {})
    }
}
