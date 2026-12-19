package com.example.fitfood.ui.registro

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
import com.example.fitfood.domain.error.rutina.RutinaError
import com.example.fitfood.domain.model.Objetivo
import com.example.fitfood.domain.model.Sexo
import com.example.fitfood.ui.rutinas.textoObjetivo
import com.example.fitfood.ui.base.components.AlertDialogOK
import com.example.fitfood.ui.registro.components.BotonCrearCuenta
import com.example.fitfood.ui.registro.components.Cabecera
import com.example.fitfood.ui.registro.components.DatosUser
import com.example.fitfood.ui.registro.components.ElegirObjetivo
import com.example.fitfood.ui.registro.components.ElegirSexo
import com.example.fitfood.ui.registro.components.Notificaciones
import com.example.fitfood.ui.registro.components.TextoIniciarSesion
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Pantalla de registro de usuario. Conecta el ViewModel con la parte visual: arma los
 * [RegistroUserEvents] y le pasa todo a [RegistroUserContent]. Las opciones de sexo y de
 * objetivo salen directamente de los enums [Sexo] y [Objetivo].
 *
 * @param modifier modificador recibido desde el AppNavHost.
 * @param viewModel ViewModel con el estado del formulario. Lo da Hilt desde el AppNavHost.
 */
@Composable
fun RegistroUserScreen(modifier: Modifier = Modifier, viewModel: RegistroUserViewModel) {
    val listaSexo = Sexo.entries
    val objetivos = Objetivo.entries
    val registroUserEvents = RegistroUserEvents(
        onNombreChange = { viewModel.onNombreChanged(it) },
        onApellidoChange = { viewModel.onApellidoChanged(it) },
        onEmailChange = { viewModel.onEmailChanged(it) },
        onPasswordChange = { viewModel.onPasswordChanged(it) },
        onFechaNacimientoChange = { viewModel.onFechaChanged(it) },
        onSexoChange = { viewModel.onSexoChanged(it) },
        onObjetivoChange = { viewModel.onObjetivoChanged(it) },
        onNotificacionesChange = { viewModel.onNotificacionesChanged(it) },
        onCrearCuentaClick = { viewModel.saveUser() },
        onCerrarDialogoError = { viewModel.onDialogoErrorCerrado() }
    )
    RegistroUserContent(
        modifier = modifier,
        registroUserState = viewModel.uiState,
        registroUserEvents = registroUserEvents,
        opcionesSexo = listaSexo,
        opcionesObjetivo = objetivos
    )
}

/**
 * Contenido visual del registro: cabecera, datos personales, sexo, objetivo, notificaciones y
 * los botones del final. No depende del ViewModel, por eso se puede usar en las previews
 * con datos de ejemplo.
 *
 * @param modifier modificador de la columna principal.
 * @param registroUserState datos actuales del formulario.
 * @param registroUserEvents funciones que se llaman cuando el usuario cambia algo.
 * @param opcionesSexo opciones que se muestran como chips en la sección de sexo.
 * @param opcionesObjetivo opciones del desplegable de objetivo.
 */
@Composable
fun RegistroUserContent(
    modifier: Modifier = Modifier,
    registroUserState: RegistroUserState,
    registroUserEvents: RegistroUserEvents,
    opcionesSexo: List<Sexo>,
    opcionesObjetivo: List<Objetivo>
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Cabecera()
        DatosUser(
            registroUserState = registroUserState,
            registroUserEvents = registroUserEvents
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
            ElegirSexo(
                opcionesSexo = opcionesSexo,
                sexoSeleccionado = registroUserState.sexoSeleccionado,
                onSexoChange = registroUserEvents.onSexoChange,
            )
        }

        // ElegirObjetivo trabaja con textos porque también lo usa editar rutina,
        // así que aquí se pasa de enum a texto y al revés.
        ElegirObjetivo(
            opcionesObjetivo = opcionesObjetivo.map { textoObjetivo(it) },
            objetivoSeleccionado = textoObjetivo(registroUserState.objetivoSeleccionado),
            onObjetivoChange = { texto ->
                val objetivo = opcionesObjetivo.first { textoObjetivo(it) == texto }
                registroUserEvents.onObjetivoChange(objetivo)
            }
        )
        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
            Notificaciones(
                activado = registroUserState.notificaciones,
                onActivadoChange = registroUserEvents.onNotificacionesChange
            )
        }
        BotonCrearCuenta(
            onClick = registroUserEvents.onCrearCuentaClick
        )
        TextoIniciarSesion(
            onClick = {}
        )
    }

    // Si hay algún campo con error, se muestra el diálogo con todos los mensajes
    val mensajeError = mensajeErrores(registroUserState)
    if (mensajeError.isNotEmpty()) {
        AlertDialogOK(
            text = mensajeError,
            onDismiss = registroUserEvents.onCerrarDialogoError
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
private fun mensajeErrores(state: RegistroUserState): String {
    return listOf(state.nombreError, state.apellidoError, state.emailError)
        .filter { it.isError() }
        .map { error ->
            when (error) {
                RutinaError.NombreVacio -> stringResource(R.string.error_nombre_vacio)
                RutinaError.AppelidoVacio -> stringResource(R.string.error_apellido_vacio)
                RutinaError.EmailInvalido -> stringResource(R.string.error_email_invalido)
                RutinaError.None -> ""
            }
        }
        .joinToString("\n")
}

/**
 * Preview del selector de sexo con una lista de ejemplo.
 */
@Preview(showBackground = true)
@Composable
fun PreviewElegirSexo() {
    var sexo by remember { mutableStateOf(Sexo.MUJER) }
    ElegirSexo(
        modifier = Modifier.padding(8.dp),
        opcionesSexo = Sexo.entries,
        sexoSeleccionado = sexo,
        onSexoChange = { sexo = it }
    )
}

/**
 * Preview de la pantalla de registro completa en modo claro, con datos de ejemplo.
 */
@Preview(name = "Registro - Claro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewRegistroClaro() {

    FitFoodTheme {
        RegistroUserContent(
            registroUserState = RegistroUserState(
                nombre = "Mateo",
                apellidos = "Tuliam",
                email = "mateo@mail.com",
                password = "123456789"
            ),
            registroUserEvents = RegistroUserEvents(
                onNombreChange = {},
                onApellidoChange = {},
                onEmailChange = {},
                onPasswordChange = {},
                onFechaNacimientoChange = { },
                onSexoChange = {},
                onObjetivoChange = { },
                onNotificacionesChange = { },
                onCrearCuentaClick = {},
                onCerrarDialogoError = {}
            ),
            opcionesSexo = Sexo.entries,
            opcionesObjetivo = Objetivo.entries
        )
    }
}

/**
 * Preview de la pantalla de registro completa en modo oscuro, con datos de ejemplo.
 */
@Preview(name = "Registro - Oscuro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewRegistroOscuro() {

    FitFoodTheme(darkTheme = true) {
        RegistroUserContent(
            registroUserState = RegistroUserState(
                nombre = "Mateo",
                apellidos = "Tulian",
                email = "mateo@mail.com",
                password = "123456789",
                sexoSeleccionado = Sexo.HOMBRE,
                objetivoSeleccionado = Objetivo.PERDER_PESO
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
            ),
            opcionesSexo = Sexo.entries,
            opcionesObjetivo = Objetivo.entries
        )
    }
}
