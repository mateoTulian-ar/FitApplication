package com.example.fitfood.domain.error.rutina

sealed class RutinaException(message: String): Exception(message) {
    class Duplicate: RutinaException("La rutina esté duplicada")

    class NotaNoExiste: RutinaException("La rutina no existe")
}