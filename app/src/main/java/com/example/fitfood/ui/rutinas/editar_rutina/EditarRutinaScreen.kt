package com.example.fitfood.ui.rutinas.editar_rutina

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitfood.R
import com.example.fitfood.ui.registro.components.ElegirObjetivo
import com.example.fitfood.ui.rutinas.editar_rutina.components.BotonesEditarRutina
import com.example.fitfood.ui.rutinas.editar_rutina.components.CabeceraRutina
import com.example.fitfood.ui.rutinas.editar_rutina.components.CampoDescripcionRutina
import com.example.fitfood.ui.rutinas.editar_rutina.components.CampoNombreRutina
import com.example.fitfood.ui.rutinas.editar_rutina.components.ElegirEjercicios
import com.example.fitfood.ui.rutinas.editar_rutina.components.ElegirNivel
import com.example.fitfood.ui.rutinas.editar_rutina.components.FilaDuracionFecha
import com.example.fitfood.ui.rutinas.editar_rutina.components.FilaSwitch
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Pantalla para editar una rutina. Define las listas de niveles, objetivos y ejercicios,
 * conecta los eventos con el ViewModel y le pasa todo a [EditarRutinaContent].
 *
 * @param modifier modificador recibido desde el AppNavHost.
 * @param viewModel ViewModel de la pantalla. Lo da Hilt desde el AppNavHost.
 */
@Composable
fun EditarRutinaScreen(modifier: Modifier = Modifier, viewModel: EditarRutinaViewModel) {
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
        onNivelChange = { viewModel.onNivelChanged(it) },
        onObjetivoChange = { viewModel.onObjetivoChanged(it) },
        onEjercicioClick = {viewModel.onEjercicioChange(opcionesEjercicios)},
        onActivdaChange = viewModel::onActiveChange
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

/**
 * Contenido visual de editar rutina. El nombre, el nivel, el objetivo y los ejercicios salen
 * del estado. La cabecera, la descripción, la duración, la fecha, el switch y los botones
 * todavía tienen valores de prueba y no están conectados al ViewModel.
 *
 * @param modifier modificador de la columna principal.
 * @param editarRutinaState estado actual de la rutina.
 * @param editarRutinaEvents funciones que se llaman cuando el usuario cambia algo.
 * @param opcionesNivel niveles que se muestran como chips.
 * @param opcionesObjetivo opciones del desplegable de objetivo.
 * @param opcionesEjercicios ejercicios disponibles para agregar a la rutina.
 */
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
                opcionesEjercicios = opcionesEjercicios  ,
                ejerciciosSeleccionados = editarRutinaState.ejerciciosSeleccionados,
                onEjercicioClick = editarRutinaEvents.onEjercicioClick
            )
        }

        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
            FilaSwitch(
                titulo = "Rutina activa",
                subtitulo = "Aparece en tu plan semanal",
                activado = editarRutinaState.rutinaActivada,
                onActivadoChange = editarRutinaEvents.onActivdaChange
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

/**
 * Datos de ejemplo que comparten las dos previews de editar rutina.
 */
private val estadoEjemplo = EditarRutinaState(
    nombreRutina = "Quema grasa full body",
    objetivoSeleccionado = "Perder peso",
    nivelSeleccionado = "Principiante",
    ejerciciosSeleccionados = listOf("Sentadilla", "Flexiones", "Cinta de correr"),
    rutinaActivada = true
)

private val eventosEjemplo = EditarRutinaEvents(
    onNivelChange = {},
    onObjetivoChange = {},
    onEjercicioClick = {},
    onActivdaChange = {}
)

private val ejerciciosEjemplo = listOf("Sentadilla", "Flexiones", "Cinta de correr", "Dominadas")

/**
 * Preview de editar rutina en modo claro, con datos de ejemplo.
 */
@Preview(name = "Editar rutina - Claro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewEditarRutinaClaro() {
    FitFoodTheme {
        EditarRutinaContent(
            editarRutinaState = estadoEjemplo,
            editarRutinaEvents = eventosEjemplo,
            opcionesNivel = listOf("Principiante", "Intermedio", "Avanzado"),
            opcionesObjetivo = listOf("Perder peso", "Ganar masa muscular"),
            opcionesEjercicios = ejerciciosEjemplo
        )
    }
}

/**
 * Preview de editar rutina en modo oscuro, con los mismos datos de ejemplo.
 */
@Preview(name = "Editar rutina - Oscuro", showBackground = true, showSystemUi = true)
@Composable
fun PreviewEditarRutinaOscuro() {
    FitFoodTheme(darkTheme = true) {
        EditarRutinaContent(
            editarRutinaState = estadoEjemplo,
            editarRutinaEvents = eventosEjemplo,
            opcionesNivel = listOf("Principiante", "Intermedio", "Avanzado"),
            opcionesObjetivo = listOf("Perder peso", "Ganar masa muscular"),
            opcionesEjercicios = ejerciciosEjemplo
        )
    }
}
