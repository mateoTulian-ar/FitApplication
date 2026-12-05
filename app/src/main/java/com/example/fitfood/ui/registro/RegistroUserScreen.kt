package com.example.fitfood.ui.registro

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import com.example.fitfood.ui.base.components.TopBar
import com.example.fitfood.ui.registro.components.BotonCrearCuenta
import com.example.fitfood.ui.registro.components.Cabecera
import com.example.fitfood.ui.registro.components.DatosUser
import com.example.fitfood.ui.registro.components.ElegirObjetivo
import com.example.fitfood.ui.registro.components.ElegirSexo
import com.example.fitfood.ui.registro.components.Notificaciones
import com.example.fitfood.ui.registro.components.TextoIniciarSesion
import com.example.fitfood.ui.theme.FitFoodTheme

@Composable
fun RegistroUserScreen(modifier: Modifier = Modifier, viewModel: RegistroUserViewModel) {
    val listaSexo = listOf("Hombre", "Mujer", "Otro")
    val objetivos = listOf("Perder peso", "Ganar musculatura", "Ganar peso")
    val registroUserEvents = RegistroUserEvents(
        onNombreChange = { viewModel.onNombreChanged(it) },
        onApellidoChange = { viewModel.onApellidoChanged(it) },
        onEmailChange = { viewModel.onEmailChanged(it) },
        onPasswordChange = { viewModel.onContraseñaChanged(it) },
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

// Pantalla completa en modo claro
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
                contraseña = "123456789"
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
