package com.example.fitfood.ui.routines

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.fitfood.domain.model.Level
import com.example.fitfood.domain.model.Objetive
import com.example.fitfood.ui.theme.AzulGanarMusculo
import com.example.fitfood.ui.theme.NaranjaPerderPeso
import com.example.fitfood.ui.theme.RosaResistencia
import com.example.fitfood.ui.theme.VerdeMantener

/**
 * Pasa el nivel de una rutina a un texto legible, para no mostrar el nombre del enum
 * (por ejemplo "PRINCIPIANTE") en pantalla. Lo usan la lista y editar rutina.
 *
 * @param level nivel de la rutina.
 * @return el texto que se muestra al user.
 */
fun levelText(level: Level): String = when (level) {
    Level.PRINCIPIANTE -> "Principiante"
    Level.INTERMEDIO -> "Intermedio"
    Level.AVANZADO -> "Avanzado"
}

/**
 * Pasa el objetivo de una rutina a un texto legible.
 *
 * @param objetive objetivo de la rutina.
 * @return el texto que se muestra al user.
 */
fun objetiveText(objetive: Objetive): String = when (objetive) {
    Objetive.PERDER_PESO -> "Perder peso"
    Objetive.GANAR_MUSCULO -> "Ganar masa muscular"
    Objetive.MANTENER_PESO -> "Mantener peso"
    Objetive.MEJORAR_RESISTENCIA -> "Mejorar resistencia"
}



/**
 * Devuelve el color de cada objetivo, para que el icono y la tarjeta no sean siempre del mismo
 * color.
 *
 * Como recibe el enum, el `when` no necesita `else`: el compilador avisa si falta un objetivo.
 *
 * @param objetive objetivo de la rutina.
 * @return el color que le corresponde.
 */
fun colorForGoal(objetive: Objetive): Color = when (objetive) {
    Objetive.PERDER_PESO -> NaranjaPerderPeso
    Objetive.GANAR_MUSCULO -> AzulGanarMusculo
    Objetive.MEJORAR_RESISTENCIA -> RosaResistencia
    Objetive.MANTENER_PESO -> VerdeMantener
}

/**
 * Devuelve el icono de cada objetivo. Antes el icono venía guardado en cada rutina, pero el
 * modelo de dominio no tiene icono porque es algo solo visual.
 *
 * @param objetive objetivo de la rutina.
 * @return el icono que le corresponde.
 */
fun iconForGoal(objetive: Objetive): ImageVector = when (objetive) {
    Objetive.PERDER_PESO -> Icons.Default.LocalFireDepartment
    Objetive.GANAR_MUSCULO -> Icons.Default.FitnessCenter
    Objetive.MEJORAR_RESISTENCIA -> Icons.Default.Favorite
    Objetive.MANTENER_PESO -> Icons.Default.Balance
}
