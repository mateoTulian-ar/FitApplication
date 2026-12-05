package com.example.fitfood.ui.editar_rutina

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.editar_rutina.components.BotonesEditarRutina
import com.example.fitfood.ui.editar_rutina.components.CabeceraRutina
import com.example.fitfood.ui.editar_rutina.components.CampoDescripcionRutina
import com.example.fitfood.ui.editar_rutina.components.CampoNombreRutina
import com.example.fitfood.ui.editar_rutina.components.ElegirEjercicios
import com.example.fitfood.ui.editar_rutina.components.ElegirNivel
import com.example.fitfood.ui.editar_rutina.components.FilaDuracionFecha
import com.example.fitfood.ui.editar_rutina.components.FilaSwitch
import com.example.fitfood.ui.registro.components.ElegirObjetivo

@Composable
fun     EditarRutinaScreen(modifier: Modifier = Modifier, viewModel: EditarRutinaViewModel) {
    val nivelEntrenamiento = listOf("Principiante", "Intermedio", "Avanzado")
    val opcionesObjetivos =
        listOf("Perder peso", "Ganar masa muscular", "Mantener peso", "Mejorar resistencia")
    val opcionesEjercicios = listOf(
        "Sentadilla",
        "Flexiones",
        "Remo con mancuerna",
        "Cinta de correr",
        "Press de banca",
        "Dominadas",
        "Zancadas",
        "Press militar",
        "Curl de bíceps",
        "Plancha abdominal"
    )

    val editarRutinaEvents = EditarRutinaEvents(
        onNivelChange = { viewModel.onNivelChanged(it)},
        onObjetivoChange = { viewModel.onObjetivoChanged(it)},
        onEjercicioClick = { }
    )
    EditarRutinaContent(
        modifier = modifier,
        opcionesNivel = nivelEntrenamiento,
        editarRutinaState = viewModel.state,
        editarRutinaEvents = editarRutinaEvents,
        opcionesObjetivo = opcionesObjetivos,
        opcionesEjercicios = opcionesEjercicios
    )
}

@Composable
fun EditarRutinaContent(
    modifier: Modifier = Modifier,
    editarRutinaState: EditarRutinaState,
    editarRutinaEvents: EditarRutinaEvents,
    opcionesNivel: List<String>,
    opcionesObjetivo: List<String>,
    opcionesEjercicios: List<String>
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        CabeceraRutina(
            nombreRutina = "Quema grasa full body",
            resumen = "Perder peso · 4 ejercicios · 45 min"
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CampoNombreRutina(
                nombre = editarRutinaState.nombreRutina,
                onNombreChange = { }
            )
            CampoDescripcionRutina(
                descripcion = "Circuito de cuerpo completo con cardio final.",
                onDescripcionChange = { }
            )

            FilaDuracionFecha(
                duracion = "45",
                onDuracionChange = { },
                fechaInicio = "02/09/2026",
                onFechaInicioChange = { }
            )
        }

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.nivel_text),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            ElegirNivel(
                opcionesNivel = opcionesNivel,
                nivelSeleccionado = editarRutinaState.nivelSeleccionado,
                onNivelChange = editarRutinaEvents.onNivelChange
            )
        }

        ElegirObjetivo(
            opcionesObjetivo = opcionesObjetivo,
            objetivoSeleccionado = editarRutinaState.objetivoSeleccionado,
            onObjetivoChange = editarRutinaEvents.onObjetivoChange
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            ElegirEjercicios(
                opcionesEjercicios = opcionesEjercicios,
                ejerciciosSeleccionados = editarRutinaState.ejerciciosSeleccionados,
                onEjercicioClick = editarRutinaEvents.onEjercicioClick
            )
        }

        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
            FilaSwitch(
                titulo = "Rutina activa",
                subtitulo = "Aparece en tu plan semanal",
                activado = true,
                onActivadoChange = { }
            )
        }

        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
            BotonesEditarRutina(
                onCancelarClick = { },
                onGuardarClick = { }
            )
        }
    }
}
