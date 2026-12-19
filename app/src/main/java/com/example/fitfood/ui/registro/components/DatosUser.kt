package com.example.fitfood.ui.registro.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.base.components.CampoFecha
import com.example.fitfood.ui.base.components.CampoPassword
import com.example.fitfood.ui.base.components.CampoTexto
import com.example.fitfood.ui.registro.RegistroUserEvents
import com.example.fitfood.ui.registro.RegistroUserState
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Bloque con los campos de datos personales: nombre, apellidos, email, contraseña y fecha de
 * nacimiento. Debajo del email y de la contraseña hay un texto chico de ayuda.
 *
 * @param registroUserState valores actuales de cada campo.
 * @param registroUserEvents funciones que se llaman al modificar cada campo.
 */
@Composable
fun DatosUser(
    registroUserState: RegistroUserState,
    registroUserEvents: RegistroUserEvents
) {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        CampoTexto(
            valor = registroUserState.nombre,
            onValorChange = registroUserEvents.onNombreChange,
            etiqueta = "Nombre",
            icono = Icons.Default.Person,
            placeholder = "Nombre"
        )
        CampoTexto(
            valor = registroUserState.apellidos,
            onValorChange = registroUserEvents.onApellidoChange,
            etiqueta = "Apellidos",
            icono = Icons.Default.Badge,
            placeholder = "Apellidos"
        )

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            CampoTexto(
                valor = registroUserState.email,
                onValorChange = registroUserEvents.onEmailChange,
                etiqueta = "Email",
                icono = Icons.Default.Email,
                placeholder = "correo@mail.com",
                tipoTeclado = KeyboardType.Email
            )
            Text(
                text = "Lo usarás para iniciar sesión",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 4.dp)
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            CampoPassword(
                valor = registroUserState.password,
                onValorChange = registroUserEvents.onPasswordChange,
            )
            Text(
                text = "Usa letras, números y un símbolo",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 4.dp)
            )
        }

        CampoFecha(
            valor = registroUserState.fechaNacimiento,
            onFechaSeleccionada = registroUserEvents.onFechaNacimientoChange,
            etiqueta = stringResource(R.string.etiqueta_fecha_nacimiento),
            modifier = Modifier
        )
    }
}

/**
 * Preview del bloque de datos personales con valores de ejemplo.
 */
@Preview(showBackground = true)
@Composable
fun PreviewDatosUser() {
    FitFoodTheme {
        DatosUser(
            registroUserState = RegistroUserState(
                nombre = "Mateo",
                apellidos = "Tulian",
                email = "mateo@mail.com",
                password = "123456789",
                fechaNacimiento = "15/03/2000"
            ),
            registroUserEvents = RegistroUserEvents(
                onNombreChange = {},
                onApellidoChange = {},
                onEmailChange = {},
                onPasswordChange = {},
                onFechaNacimientoChange = {},
                onSexoChange = {},
                onObjetivoChange = {},
                onNotificacionesChange = {},
                onCrearCuentaClick = {},
                onCerrarDialogoError = {}
            )
        )
    }
}
