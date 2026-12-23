package com.example.fitfood.ui.base.data

import com.example.fitfood.domain.model.Exercise
import com.example.fitfood.domain.model.MuscleGroup
import com.example.fitfood.domain.model.Level
import com.example.fitfood.domain.model.Objetive
import com.example.fitfood.domain.model.Routine

/**
 * Rutinas de prueba que usan la lista y editar rutina mientras no haya repositorio. Ya usan el
 * modelo de dominio [Routine], así cuando llegue el repositorio solo cambia de dónde salen.
 */
object FalseRoutines {

    private val squat = Exercise(1, "Sentadilla", MuscleGroup.PIERNAS)
    private val pushUps = Exercise(2, "Flexiones", MuscleGroup.PECHO)
    private val row = Exercise(3, "Remo con mancuerna", MuscleGroup.ESPALDA)
    private val treadmill = Exercise(4, "Cinta de correr", MuscleGroup.CARDIO)
    private val benchPress = Exercise(5, "Press de banca", MuscleGroup.PECHO)
    private val pullUps = Exercise(6, "Dominadas", MuscleGroup.ESPALDA)
    private val lunges = Exercise(7, "Zancadas", MuscleGroup.PIERNAS)
    private val militaryPress = Exercise(8, "Press militar", MuscleGroup.HOMBROS)
    private val plank = Exercise(10, "Plancha abdominal", MuscleGroup.CORE)

    val falseRoutines = listOf(
        Routine(
            id = 1,
            name = "Quema grasa full body",
            description = "Circuito de cuerpo completo con cardio final.",
            level = Level.PRINCIPIANTE,
            objetive = Objetive.PERDER_PESO,
            durationMinutes = 45,
            startDate = "02/09/2026",
            active = true,
            exercises = listOf(squat, pushUps, row, treadmill)
        ),
        Routine(
            id = 2,
            name = "Torso-pierna hipertrofia",
            description = "Rutina dividida en torso y pierna para ganar volumen.",
            level = Level.INTERMEDIO,
            objetive = Objetive.GANAR_MUSCULO,
            durationMinutes = 60,
            startDate = "07/09/2026",
            active = true,
            exercises = listOf(benchPress, pullUps, squat, lunges)
        ),
        Routine(
            id = 3,
            name = "Cardio y core",
            description = "Cardio moderado y trabajo de zona media.",
            level = Level.PRINCIPIANTE,
            objetive = Objetive.MEJORAR_RESISTENCIA,
            durationMinutes = 35,
            startDate = "14/09/2026",
            active = true,
            exercises = listOf(treadmill, plank, lunges)
        ),
        Routine(
            id = 4,
            name = "Mantenimiento general",
            description = "Rutina equilibrada para mantener la forma.",
            level = Level.INTERMEDIO,
            objetive = Objetive.MANTENER_PESO,
            durationMinutes = 50,
            startDate = "21/09/2026",
            active = false,
            exercises = listOf(squat, pushUps, row, plank)
        ),
        Routine(
            id = 5,
            name = "Fuerza avanzada 5x5",
            description = "Cinco series de cinco repeticiones con cargas altas.",
            level = Level.AVANZADO,
            objetive = Objetive.GANAR_MUSCULO,
            durationMinutes = 75,
            startDate = "28/09/2026",
            active = false,
            exercises = listOf(squat, benchPress, row, militaryPress, pullUps)
        )
    )

    /**
     * Busca una rutina de prueba por su id.
     *
     * @param id id de la rutina.
     * @return la rutina, o null si no hay ninguna con ese id.
     */
    fun findById(id: Int): Routine? = falseRoutines.find { it.id == id }
}
