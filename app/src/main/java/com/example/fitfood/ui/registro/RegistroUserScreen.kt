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
 * [RegistroUserEvents] y le pasa todo a [RegistroUserContent]. Por ahora las opciones de
 * sexo y de objetivo están escritas a mano.
 *
 * @param modifier modificador recibido desde el AppNavHost.
 * @param viewModel ViewModel con el estado del formulario. Lo da Hilt desde el AppNavHost.
 */
@Composable
fun RegistroUserScreen(modifier: Modifier = Modifier, viewModel: RegistroUserViewModel) {
    val listaSexo = listOf("Hombre", "Mujer", "Otro")
    val objetivos = listOf("Perder peso", "Ganar musculatura", "Ganar peso")
    val registroUserEvents = RegistroUserEvents(
        onNombreChange = { viewModel.onNombreChanged(it) },
        onApellidoChange = { viewModel.onApellidoChanged(it) },
        onEmailChange = { viewModel.onEmailChanged(it) },
        onPasswordChange = { viewModel.onPasswordChanged(it) },
        onFechaNacimientoChange = { viewModel.onFechaChanged(it) },
        onSexoChange = { viewModel.onSexoChanged(it) },
        onObjetivoChange = { viewModel.onObjetivoChanged(it) },
        onNotificacionesChange = { viewModel.onNotificacionesChanged(it) }
    )
    RegistroUserContent(
        modifier = modifier,
        registroUserState = viewModel.state,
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
    opcionesSexo: List<String>,
    opcionesObjetivo: List<String>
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

        ElegirObjetivo(
            opcionesObjetivo = opcionesObjetivo,
            objetivoSeleccionado = registroUserState.objetivoSeleccionado,
            onObjetivoChange = registroUserEvents.onObjetivoChange
        )
        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
            Notificaciones(
                activado = registroUserState.notificaciones,
                onActivadoChange = registroUserEvents.onNotificacionesChange
            )
        }
        BotonCrearCuenta(
            onClick = { }
        )
        TextoIniciarSesion(
            onClick = {}
        )
    }
}

/**
 * Preview del selector de sexo con una lista de ejemplo.
 */
@Preview(showBackground = true)
@Composable
fun PreviewElegirSexo() {
    val listaEjemplo = listOf("Hombre", "Mujer", "Otro")
    var sexo by remember { mutableStateOf("Mujer") }
    ElegirSexo(
        modifier = Modifier.padding(8.dp),
        opcionesSexo = listaEjemplo,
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
    val listaEjemplo = listOf("Hombre", "Mujer", "Otro")
    val objetivos = listOf("Perder peso", "Ganar musculatura")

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
                onNotificacionesChange = { }
            ),
            opcionesSexo = listaEjemplo,
            opcionesObjetivo = objetivos
        )
    }
}

/**
 * Preview de la pantalla de registro completa en modo oscuro, con datos de ejemplo.
 */
@Preview(name = "Registro - Oscuro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewRegistroOscuro() {
    val listaEjemplo = listOf("Hombre", "Mujer", "Otro")
    val objetivos = listOf("Perder peso", "Ganar musculatura")

    FitFoodTheme(darkTheme = true) {
        RegistroUserContent(
            registroUserState = RegistroUserState(
                nombre = "Mateo",
                apellidos = "Tulian",
                email = "mateo@mail.com",
                password = "123456789",
                sexoSeleccionado = "Hombre",
                objetivoSeleccionado = "Perder peso"
            ),
            registroUserEvents = RegistroUserEvents(
                onNombreChange = {},
                onApellidoChange = {},
                onEmailChange = {},
                onPasswordChange = {},
                onFechaNacimientoChange = {},
                onSexoChange = {},
                onObjetivoChange = {},
                onNotificacionesChange = {}
            ),
            opcionesSexo = listaEjemplo,
            opcionesObjetivo = objetivos
        )
    }
}
