package com.example.fitfood.domain.error.routine

sealed class RoutineException(message: String): Exception(message) {
    class Duplicate: RoutineException("La rutina esté duplicada")

    class RoutineNotFound: RoutineException("La rutina no existe")
}