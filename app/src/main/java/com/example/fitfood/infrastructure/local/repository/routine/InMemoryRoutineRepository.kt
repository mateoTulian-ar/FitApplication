package com.example.fitfood.infrastructure.local.repository.routine

import com.example.fitfood.domain.error.routine.RoutineException
import com.example.fitfood.domain.model.Exercise
import com.example.fitfood.domain.model.MuscleGroup
import com.example.fitfood.domain.model.Level
import com.example.fitfood.domain.model.Objetive
import com.example.fitfood.domain.model.Routine
import com.example.fitfood.domain.repository.routine.RoutineRepository
import com.example.fitfood.domain.result.BaseResult
import kotlinx.coroutines.delay
import javax.inject.Inject

class InMemoryRoutineRepository @Inject constructor() : RoutineRepository {
    private val routinesList = mutableListOf<Routine>()

    // Ejercicios de prueba que usan las rutinas de abajo
    private val squat = Exercise(1, "Sentadilla", MuscleGroup.PIERNAS)
    private val pushUps = Exercise(2, "Flexiones", MuscleGroup.PECHO)
    private val row = Exercise(3, "Remo con mancuerna", MuscleGroup.ESPALDA)
    private val treadmill = Exercise(4, "Cinta de correr", MuscleGroup.CARDIO)
    private val benchPress = Exercise(5, "Press de banca", MuscleGroup.PECHO)
    private val pullUps = Exercise(6, "Dominadas", MuscleGroup.ESPALDA)
    private val lunges = Exercise(7, "Zancadas", MuscleGroup.PIERNAS)
    private val militaryPress = Exercise(8, "Press militar", MuscleGroup.HOMBROS)
    private val plank = Exercise(10, "Plancha abdominal", MuscleGroup.CORE)

    /**
     * Carga unas rutinas de prueba al crear el repositorio, para que la app no arranque vacía.
     */
    init {
        routinesList.addAll(
            listOf(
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
        )
    }

    override suspend fun getRoutines(): BaseResult<List<Routine>, RoutineException> {
        delay(2000)
        return BaseResult.Success(data = routinesList)
    }

    override suspend fun getRoutine(id: Int): BaseResult<Routine, RoutineException> {
        val routine = routinesList.find { it.id == id }
        return if (routine != null) {
            BaseResult.Success(routine)
        } else {
            BaseResult.Error(RoutineException.RoutineNotFound())
        }
    }

    override suspend fun insert(routine: Routine): BaseResult<Unit, RoutineException> {
        val duplicate = routinesList.any { it.name.equals(routine.name, ignoreCase = true) }

        return if (duplicate) {
            BaseResult.Error(RoutineException.Duplicate())
        } else {
            routinesList.add(routine)
            BaseResult.Success(
                Unit
            )
        }
    }

    override suspend fun update(routine: Routine): BaseResult<Unit, RoutineException> {
        TODO("Not yet implemented")
    }

    override suspend fun delete(id: Int): BaseResult<Unit, RoutineException> {
        val delete = routinesList.removeAll { it.id == id }
        return if (delete) {
            BaseResult.Success(Unit)
        } else {
            BaseResult.Error(RoutineException.RoutineNotFound())
        }
    }
}