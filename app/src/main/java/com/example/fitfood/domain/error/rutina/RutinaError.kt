package com.example.fitfood.domain.error.rutina

sealed class RutinaError() {
    data object None : RutinaError()

    fun isError() = this != None

    data object NombreVacio : RutinaError()
    data object AppelidoVacio : RutinaError()
    data object EmailInvalido : RutinaError()
}