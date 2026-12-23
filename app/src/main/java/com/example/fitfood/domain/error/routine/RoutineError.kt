package com.example.fitfood.domain.error.routine

sealed class RoutineError() {
    data object None : RoutineError()

    fun isError() = this != None
}