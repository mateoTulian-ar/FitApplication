package com.example.fitfood.domain.validator

import com.example.fitfood.domain.error.rutina.RutinaError
import javax.inject.Inject

class UserValidator @Inject constructor() {

    fun nombreVacio(nombre: String): RutinaError {
        return if (nombre.isBlank()) {
            RutinaError.NombreVacio
        } else {
            RutinaError.None
        }
    }

    fun apellidoVacio(apellido: String): RutinaError {
        return if (apellido.isBlank()) {
            RutinaError.AppelidoVacio
        } else {
            RutinaError.None
        }
    }

    fun emailInvalido(email: String): RutinaError {
        val emailValido = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        return if (!emailValido.matches(email)) {
            RutinaError.EmailInvalido
        } else {
            RutinaError.None
        }
    }
}