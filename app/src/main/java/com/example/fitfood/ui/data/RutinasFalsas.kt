package com.example.fitfood.ui.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import com.example.fitfood.ui.lista_rutinas.Rutina

object RutinasFalsas {
    val rutinasFalsas = listOf(
        Rutina(
            1,
            Icons.Default.LocalFireDepartment,
            "Quema grasa full body",
            "Principiante",
            "45 min",
            "4 ejercicios",
            "Perder peso",
            true
        ),
        Rutina(
            2,
            Icons.Default.FitnessCenter,
            "Torso-pierna hipertrofia",
            "Intermedio",
            "60 min",
            "4 ejercicios",
            "Ganar masa muscular",
            true
        ),
        Rutina(
            3,
            Icons.Default.Favorite,
            "Cardio y core",
            "Principiante",
            "35 min",
            "3 ejercicios",
            "Mejorar resistencia",
            true
        ),
        Rutina(
            4,
            Icons.Default.Balance,
            "Mantenimiento general",
            "Intermedio",
            "50 min",
            "4 ejercicios",
            "Mantener peso",
            false
        ),
        Rutina(
            5,
            Icons.Default.FitnessCenter,
            "Fuerza avanzada 5x5",
            "Avanzado",
            "75 min",
            "5 ejercicios",
            "Ganar masa muscular",
            false
        )
    )

    fun buscarPorId(id: Int): Rutina? = rutinasFalsas.find { it.id == id }

}