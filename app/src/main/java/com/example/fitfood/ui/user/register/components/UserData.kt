package com.example.fitfood.ui.user.register.components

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
import com.example.fitfood.ui.base.components.DateField
import com.example.fitfood.ui.base.components.PasswordField
import com.example.fitfood.ui.base.components.TextField
import com.example.fitfood.ui.user.register.RegisterUserEvents
import com.example.fitfood.ui.user.register.RegisterUserState
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Bloque con los campos de datos personales: nombre, apellidos, email, contraseña y fecha de
 * nacimiento. Debajo del email y de la contraseña hay un texto chico de ayuda.
 *
 * @param registerUserState valores actuales de cada campo.
 * @param registerUserEvents funciones que se llaman al modificar cada campo.
 */
@Composable
fun UserData(
    registerUserState: RegisterUserState,
    registerUserEvents: RegisterUserEvents
) {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextField(
            value = registerUserState.name,
            onValueChange = registerUserEvents.onNameChange,
            label = "Nombre",
            icon = Icons.Default.Person,
            placeholder = "Nombre"
        )
        TextField(
            value = registerUserState.surname,
            onValueChange = registerUserEvents.onSurnameChange,
            label = "Apellidos",
            icon = Icons.Default.Badge,
            placeholder = "Apellidos"
        )

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            TextField(
                value = registerUserState.email,
                onValueChange = registerUserEvents.onEmailChange,
                label = "Email",
                icon = Icons.Default.Email,
                placeholder = "correo@mail.com",
                keyboardType = KeyboardType.Email
            )
            Text(
                text = "Lo usarás para iniciar sesión",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 4.dp)
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            PasswordField(
                value = registerUserState.password,
                onValueChange = registerUserEvents.onPasswordChange,
            )
            Text(
                text = "Usa letras, números y un símbolo",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 4.dp)
            )
        }

        DateField(
            value = registerUserState.dateOfBirth,
            onDateSelected = registerUserEvents.onDateOfBirthChange,
            label = stringResource(R.string.etiqueta_fecha_nacimiento),
            modifier = Modifier
        )
    }
}

/**
 * Preview del bloque de datos personales con valores de ejemplo.
 */
@Preview(showBackground = true)
@Composable
fun PreviewUserData() {
    FitFoodTheme {
        UserData(
            registerUserState = RegisterUserState(
                name = "Mateo",
                surname = "Tulian",
                email = "mateo@mail.com",
                password = "123456789",
                dateOfBirth = "15/03/2000"
            ),
            registerUserEvents = RegisterUserEvents(
                onNameChange = {},
                onSurnameChange = {},
                onEmailChange = {},
                onPasswordChange = {},
                onDateOfBirthChange = {},
                onSexChange = {},
                onObjetiveChange = {},
                onNotificationsChange = {},
                onCreateAccountClick = {},
                onCloseErrorDialog = {}
            )
        )
    }
}
