package com.example.fitfood.ui.rutinas.editar_rutina.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Cabecera con un icono de fuego a la izquierda y, al lado, el nombre de la rutina con un
 * resumen abajo. También se reutiliza en la lista de rutinas.
 *
 * @param modifier modificador opcional.
 * @param nombreRutina título principal. Se muestra en una sola línea.
 * @param resumen texto secundario, por ejemplo el objetivo, la cantidad de ejercicios y la duración.
 */
@Composable
fun CabeceraRutina(
    modifier: Modifier = Modifier,
    nombreRutina: String,
    resumen: String
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.secondary,
                shape = RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp)
            )
            .padding(horizontal = 20.dp, vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.tertiary),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.icono_fuego),
                contentDescription = "",
                tint = Color.White,
                modifier = Modifier.size(30.dp)
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = nombreRutina,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSecondary,
                maxLines = 1,
            )
            Text(
                text = resumen,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSecondary
            )
        }
    }
}

/**
 * Preview de la cabecera de rutina con un nombre y un resumen de ejemplo.
 */
@Preview(showBackground = true)
@Composable
fun PreviewCabeceraRutina() {
    FitFoodTheme {
        CabeceraRutina(
            nombreRutina = "Quema grasa full body",
            resumen = "Perder peso · 4 ejercicios · 45 min"
        )
    }
}
