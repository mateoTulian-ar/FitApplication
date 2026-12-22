package com.example.fitfood.ui.user.register.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Cabecera de la pantalla de registro. Muestra el logo de las pesas dentro de un círculo y,
 * debajo, los dos mensajes de bienvenida. No recibe parámetros porque los textos salen de
 * strings.xml.
 */
@Composable
fun RegisterHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.secondary,
                shape = RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp)
            )
            .padding(vertical = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier,
            verticalArrangement = Arrangement.spacedBy(6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(75.dp)
                    .clip(CircleShape)
                    .background(color = MaterialTheme.colorScheme.tertiary),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.pesas_gym),
                    contentDescription = stringResource(R.string.imagen_pesas),
                    modifier = Modifier.size(36.dp)
                )
            }

            Text(
                text = stringResource(R.string.mensaje_bienvenida),
                color = MaterialTheme.colorScheme.onSecondary,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = stringResource(R.string.text_crear_cuenta),
                color = MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.8f),
                style = MaterialTheme.typography.titleSmall
            )
        }
    }
}

/**
 * Preview de la cabecera del registro con el tema de la app.
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewRegisterHeader(){
    FitFoodTheme() {
        RegisterHeader()
    }
}