package com.example.fitfood.ui.user.register

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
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
import com.example.fitfood.domain.error.routine.RoutineError
import com.example.fitfood.domain.error.user.UserError
import com.example.fitfood.domain.model.Objetive
import com.example.fitfood.domain.model.Sex
import com.example.fitfood.ui.routines.objetiveText
import com.example.fitfood.ui.base.components.AlertDialogOK
import com.example.fitfood.ui.user.register.components.CreateAccountButton
import com.example.fitfood.ui.user.register.components.RegisterHeader
import com.example.fitfood.ui.user.register.components.UserData
import com.example.fitfood.ui.user.register.components.SelectObjetive
import com.example.fitfood.ui.user.register.components.SelectSex
import com.example.fitfood.ui.user.register.components.Notifications
import com.example.fitfood.ui.user.register.components.LoginText
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Pantalla de registro de user. Conecta el ViewModel con la parte visual: arma los
 * [RegisterUserEvents] y le pasa todo a [RegisterUserContent]. Las opciones de sexo y de
 * objetivo salen directamente de los enums [Sex] y [Objetive].
 *
 * @param modifier modificador recibido desde el AppNavHost.
 * @param viewModel ViewModel con el estado del formulario. Lo da Hilt desde el AppNavHost.
 */
@Composable
fun RegisterUserScreen(modifier: Modifier = Modifier, viewModel: RegisterUserViewModel) {
    val sexList = Sex.entries
    val objetives = Objetive.entries
    val registerUserEvents = RegisterUserEvents(
        onNameChange = { viewModel.onNameChanged(it) },
        onSurnameChange = { viewModel.onSurnameChanged(it) },
        onEmailChange = { viewModel.onEmailChanged(it) },
        onPasswordChange = { viewModel.onPasswordChanged(it) },
        onDateOfBirthChange = { viewModel.onDateOfBirthChanged(it) },
        onSexChange = { viewModel.onSexChanged(it) },
        onObjetiveChange = { viewModel.onObjetiveChanged(it) },
        onNotificationsChange = { viewModel.onNotificationsChanged(it) },
        onCreateAccountClick = { viewModel.saveUser() },
        onCloseErrorDialog = { viewModel.onErrorDialogClosed() }
    )
    RegisterUserContent(
        modifier = modifier,
        registerUserState = viewModel.uiState,
        registerUserEvents = registerUserEvents,
        sexOptions = sexList,
        objetiveOptions = objetives
    )
}

/**
 * Contenido visual del registro: cabecera, datos personales, sexo, objetivo, notificaciones y
 * los botones del final. No depende del ViewModel, por eso se puede usar en las previews
 * con datos de ejemplo.
 *
 * @param modifier modificador de la columna principal.
 * @param registerUserState datos actuales del formulario.
 * @param registerUserEvents funciones que se llaman cuando el user cambia algo.
 * @param sexOptions opciones que se muestran como chips en la sección de sexo.
 * @param objetiveOptions opciones del desplegable de objetivo.
 */
@Composable
fun RegisterUserContent(
    modifier: Modifier = Modifier,
    registerUserState: RegisterUserState,
    registerUserEvents: RegisterUserEvents,
    sexOptions: List<Sex>,
    objetiveOptions: List<Objetive>
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        RegisterHeader()
        UserData(
            registerUserState = registerUserState,
            registerUserEvents = registerUserEvents
        )
        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.sexo_text),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            SelectSex(
                sexOptions = sexOptions,
                selectedSex = registerUserState.selectedSex,
                onSexChange = registerUserEvents.onSexChange,
            )
        }

        // SelectObjetive trabaja con textos porque también lo usa editar rutina,
        // así que aquí se pasa de enum a texto y al revés.
        SelectObjetive(
            objetiveOptions = objetiveOptions.map { objetiveText(it) },
            selectedObjetive = objetiveText(registerUserState.selectedObjetive),
            onObjetiveChange = { text ->
                val objetive = objetiveOptions.first { objetiveText(it) == text }
                registerUserEvents.onObjetiveChange(objetive)
            }
        )
        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
            Notifications(
                enabled = registerUserState.notifications,
                onEnabledChange = registerUserEvents.onNotificationsChange
            )
        }
        CreateAccountButton(
            onClick = registerUserEvents.onCreateAccountClick
        )
        LoginText(
            onClick = {}
        )
    }

    // Si hay algún campo con error, se muestra el diálogo con todos los mensajes
    val errorMessage = errorMessages(registerUserState)
    if (errorMessage.isNotEmpty()) {
        AlertDialogOK(
            text = errorMessage,
            onDismiss = registerUserEvents.onCloseErrorDialog
        )
    }
}

/**
 * Junta en un solo texto (una línea por error) los mensajes de los campos que están mal.
 * Devuelve un texto vacío si no hay errores.
 *
 * @param state estado actual del formulario.
 */
@Composable
private fun errorMessages(state: RegisterUserState): String {
    return listOf(state.nameError, state.surnameError, state.emailError)
        .filter { it.isError() }
        .map { error ->
            when (error) {
                UserError.EmptyName -> stringResource(R.string.error_nombre_vacio)
                UserError.EmptySurname -> stringResource(R.string.error_apellido_vacio)
                UserError.InvalidEmail -> stringResource(R.string.error_email_invalido)
                UserError.None -> ""
                else -> {}
            }
        }
        .joinToString("\n")
}

/**
 * Preview del selector de sexo con una lista de ejemplo.
 */
@Preview(showBackground = true)
@Composable
fun PreviewSelectSex() {
    var sex by remember { mutableStateOf(Sex.MUJER) }
    SelectSex(
        modifier = Modifier.padding(8.dp),
        sexOptions = Sex.entries,
        selectedSex = sex,
        onSexChange = { sex = it }
    )
}

/**
 * Preview de la pantalla de registro completa en modo claro, con datos de ejemplo.
 */
@Preview(name = "Registro - Claro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewRegisterLight() {

    FitFoodTheme {
        RegisterUserContent(
            registerUserState = RegisterUserState(
                name = "Mateo",
                surname = "Tuliam",
                email = "mateo@mail.com",
                password = "123456789"
            ),
            registerUserEvents = RegisterUserEvents(
                onNameChange = {},
                onSurnameChange = {},
                onEmailChange = {},
                onPasswordChange = {},
                onDateOfBirthChange = { },
                onSexChange = {},
                onObjetiveChange = { },
                onNotificationsChange = { },
                onCreateAccountClick = {},
                onCloseErrorDialog = {}
            ),
            sexOptions = Sex.entries,
            objetiveOptions = Objetive.entries
        )
    }
}

/**
 * Preview de la pantalla de registro completa en modo oscuro, con datos de ejemplo.
 */
@Preview(name = "Registro - Oscuro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewRegisterDark() {

    FitFoodTheme(darkTheme = true) {
        RegisterUserContent(
            registerUserState = RegisterUserState(
                name = "Mateo",
                surname = "Tulian",
                email = "mateo@mail.com",
                password = "123456789",
                selectedSex = Sex.HOMBRE,
                selectedObjetive = Objetive.PERDER_PESO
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
            ),
            sexOptions = Sex.entries,
            objetiveOptions = Objetive.entries
        )
    }
}
