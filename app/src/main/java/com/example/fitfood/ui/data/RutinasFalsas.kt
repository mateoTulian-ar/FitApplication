package com.example.fitfood.ui.data

import com.example.fitfood.domain.model.Ejercicio
import com.example.fitfood.domain.model.GrupoMuscular
import com.example.fitfood.domain.model.Nivel
import com.example.fitfood.domain.model.Objetivo
import com.example.fitfood.domain.model.Rutina

/**
 * Rutinas de prueba que usan la lista y editar rutina mientras no haya repositorio. Ya usan el
 * modelo de dominio [Rutina], así cuando llegue el repositorio solo cambia de dónde salen.
 */
object RutinasFalsas {

    private val sentadilla = Ejercicio(1, "Sentadilla", GrupoMuscular.PIERNAS)
    private val flexiones = Ejercicio(2, "Flexiones", GrupoMuscular.PECHO)
    private val remo = Ejercicio(3, "Remo con mancuerna", GrupoMuscular.ESPALDA)
    private val cinta = Ejercicio(4, "Cinta de correr", GrupoMuscular.CARDIO)
    private val pressBanca = Ejercicio(5, "Press de banca", GrupoMuscular.PECHO)
    private val dominadas = Ejercicio(6, "Dominadas", GrupoMuscular.ESPALDA)
    private val zancadas = Ejercicio(7, "Zancadas", GrupoMuscular.PIERNAS)
    private val pressMilitar = Ejercicio(8, "Press militar", GrupoMuscular.HOMBROS)
    private val plancha = Ejercicio(10, "Plancha abdominal", GrupoMuscular.CORE)

    val rutinasFalsas = listOf(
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

    /**
     * Busca una rutina de prueba por su id.
     *
     * @param id id de la rutina.
     * @return la rutina, o null si no hay ninguna con ese id.
     */
    fun buscarPorId(id: Int): Rutina? = rutinasFalsas.find { it.id == id }
}
