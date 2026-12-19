package com.example.fitfood.infraestructure.local.repository.rutina

import com.example.fitfood.domain.error.rutina.RutinaException
import com.example.fitfood.domain.model.Ejercicio
import com.example.fitfood.domain.model.GrupoMuscular
import com.example.fitfood.domain.model.Nivel
import com.example.fitfood.domain.model.Objetivo
import com.example.fitfood.domain.model.Rutina
import com.example.fitfood.domain.repository.rutina.RutinaRepository
import com.example.fitfood.domain.result.BaseResult
import kotlinx.coroutines.delay
import javax.inject.Inject

class InMemoryRutinaRepository @Inject constructor() : RutinaRepository {
    private val listaRutinas = mutableListOf<Rutina>()

    // Ejercicios de prueba que usan las rutinas de abajo
    private val sentadilla = Ejercicio(1, "Sentadilla", GrupoMuscular.PIERNAS)
    private val flexiones = Ejercicio(2, "Flexiones", GrupoMuscular.PECHO)
    private val remo = Ejercicio(3, "Remo con mancuerna", GrupoMuscular.ESPALDA)
    private val cinta = Ejercicio(4, "Cinta de correr", GrupoMuscular.CARDIO)
    private val pressBanca = Ejercicio(5, "Press de banca", GrupoMuscular.PECHO)
    private val dominadas = Ejercicio(6, "Dominadas", GrupoMuscular.ESPALDA)
    private val zancadas = Ejercicio(7, "Zancadas", GrupoMuscular.PIERNAS)
    private val pressMilitar = Ejercicio(8, "Press militar", GrupoMuscular.HOMBROS)
    private val plancha = Ejercicio(10, "Plancha abdominal", GrupoMuscular.CORE)

    /**
     * Carga unas rutinas de prueba al crear el repositorio, para que la app no arranque vacía.
     */
    init {
        listaRutinas.addAll(
            listOf(
                Rutina(
                    id = 1,
                    nombre = "Quema grasa full body",
                    descripcion = "Circuito de cuerpo completo con cardio final.",
                    nivel = Nivel.PRINCIPIANTE,
                    objetivo = Objetivo.PERDER_PESO,
                    duracionMinutos = 45,
                    fechaInicio = "02/09/2026",
                    activa = true,
                    ejercicios = listOf(sentadilla, flexiones, remo, cinta)
                ),
                Rutina(
                    id = 2,
                    nombre = "Torso-pierna hipertrofia",
                    descripcion = "Rutina dividida en torso y pierna para ganar volumen.",
                    nivel = Nivel.INTERMEDIO,
                    objetivo = Objetivo.GANAR_MUSCULO,
                    duracionMinutos = 60,
                    fechaInicio = "07/09/2026",
                    activa = true,
                    ejercicios = listOf(pressBanca, dominadas, sentadilla, zancadas)
                ),
                Rutina(
                    id = 3,
                    nombre = "Cardio y core",
                    descripcion = "Cardio moderado y trabajo de zona media.",
                    nivel = Nivel.PRINCIPIANTE,
                    objetivo = Objetivo.MEJORAR_RESISTENCIA,
                    duracionMinutos = 35,
                    fechaInicio = "14/09/2026",
                    activa = true,
                    ejercicios = listOf(cinta, plancha, zancadas)
                ),
                Rutina(
                    id = 4,
                    nombre = "Mantenimiento general",
                    descripcion = "Rutina equilibrada para mantener la forma.",
                    nivel = Nivel.INTERMEDIO,
                    objetivo = Objetivo.MANTENER_PESO,
                    duracionMinutos = 50,
                    fechaInicio = "21/09/2026",
                    activa = false,
                    ejercicios = listOf(sentadilla, flexiones, remo, plancha)
                ),
                Rutina(
                    id = 5,
                    nombre = "Fuerza avanzada 5x5",
                    descripcion = "Cinco series de cinco repeticiones con cargas altas.",
                    nivel = Nivel.AVANZADO,
                    objetivo = Objetivo.GANAR_MUSCULO,
                    duracionMinutos = 75,
                    fechaInicio = "28/09/2026",
                    activa = false,
                    ejercicios = listOf(sentadilla, pressBanca, remo, pressMilitar, dominadas)
                )
            )
        )
    }

    override suspend fun getRutinas(): BaseResult<List<Rutina>> {
        delay(2000)
        return BaseResult.Success(data = listaRutinas)
    }

    override suspend fun getRutina(id: Int): BaseResult<Rutina> {
        val rutina = listaRutinas.find { it.id == id }
        return if (rutina != null) {
            BaseResult.Success(rutina)
        } else {
            BaseResult.Error(RutinaException.NotaNoExiste())
        }
    }

    override suspend fun insert(rutina: Rutina): BaseResult<Unit> {
        val duplicate = listaRutinas.any { it.nombre.equals(rutina.nombre, ignoreCase = true) }

        return if (duplicate) {
            BaseResult.Error(RutinaException.Duplicate())
        } else {
            listaRutinas.add(rutina)
            BaseResult.Success(
                Unit
            )
        }
    }

    override suspend fun update(rutina: Rutina): BaseResult<Unit> {
        TODO("Not yet implemented")
    }

    override suspend fun delete(id: Int): BaseResult<Unit> {
        val delete = listaRutinas.removeAll { it.id == id }
        return if (delete) {
            BaseResult.Success(Unit)
        } else {
            BaseResult.Error(RutinaException.NotaNoExiste())
        }
    }
}