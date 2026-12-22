package com.example.fitfood.domain.validator

import com.example.fitfood.domain.error.routine.RoutineError
import javax.inject.Inject

class UserValidator @Inject constructor() {

    fun emptyName(name: String): RoutineError {
        return if (name.isBlank()) {
            RoutineError.EmptyName
        } else {
            RoutineError.None
        }
    }

    fun emptySurname(surname: String): RoutineError {
        return if (surname.isBlank()) {
            RoutineError.EmptySurname
        } else {
            RoutineError.None
        }
    }

    fun invalidEmail(email: String): RoutineError {
        val validEmail = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        return if (!validEmail.matches(email)) {
            RoutineError.InvalidEmail
        } else {
            RoutineError.None
        }
    }
}