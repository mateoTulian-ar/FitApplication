package com.example.fitfood.ui.rutinas

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.fitfood.domain.model.Nivel
import com.example.fitfood.domain.model.Objetivo
import com.example.fitfood.ui.theme.AzulGanarMusculo
import com.example.fitfood.ui.theme.NaranjaPerderPeso
import com.example.fitfood.ui.theme.RosaResistencia
import com.example.fitfood.ui.theme.VerdeMantener

/**
 * Pasa el nivel de una rutina a un texto legible, para no mostrar el nombre del enum
 * (por ejemplo "PRINCIPIANTE") en pantalla. Lo usan la lista y editar rutina.
 *
 * @param nivel nivel de la rutina.
 * @return el texto que se muestra al usuario.
 */
fun textoNivel(nivel: Nivel): String = when (nivel) {
    Nivel.PRINCIPIANTE -> "Principiante"
    Nivel.INTERMEDIO -> "Intermedio"
    Nivel.AVANZADO -> "Avanzado"
}

/**
 * Pasa el objetivo de una rutina a un texto legible.
 *
 * @param objetivo objetivo de la rutina.
 * @return el texto que se muestra al usuario.
 */
fun textoObjetivo(objetivo: Objetivo): String = when (objetivo) {
    Objetivo.PERDER_PESO -> "Perder peso"
    Objetivo.GANAR_MUSCULO -> "Ganar masa muscular"
    Objetivo.MANTENER_PESO -> "Mantener peso"
    Objetivo.MEJORAR_RESISTENCIA -> "Mejorar resistencia"
}



/**
 * Devuelve el color de cada objetivo, para que el icono y la tarjeta no sean siempre del mismo
 * color.
 *
 * Como recibe el enum, el `when` no necesita `else`: el compilador avisa si falta un objetivo.
 *
 * @param objetivo objetivo de la rutina.
 * @return el color que le corresponde.
 */
fun colorSegunObjetivo(objetivo: Objetivo): Color = when (objetivo) {
    Objetivo.PERDER_PESO -> NaranjaPerderPeso
    Objetivo.GANAR_MUSCULO -> AzulGanarMusculo
    Objetivo.MEJORAR_RESISTENCIA -> RosaResistencia
    Objetivo.MANTENER_PESO -> VerdeMantener
}

/**
 * Devuelve el icono de cada objetivo. Antes el icono venía guardado en cada rutina, pero el
 * modelo de dominio no tiene icono porque es algo solo visual.
 *
 * @param objetivo objetivo de la rutina.
 * @return el icono que le corresponde.
 */
fun iconoSegunObjetivo(objetivo: Objetivo): ImageVector = when (objetivo) {
    Objetivo.PERDER_PESO -> Icons.Default.LocalFireDepartment
    Objetivo.GANAR_MUSCULO -> Icons.Default.FitnessCenter
    Objetivo.MEJORAR_RESISTENCIA -> Icons.Default.Favorite
    Objetivo.MANTENER_PESO -> Icons.Default.Balance
}
