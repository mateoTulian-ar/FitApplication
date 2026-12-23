package com.example.fitfood.domain.validator.user

import com.example.fitfood.domain.error.password.PasswordError
import com.example.fitfood.domain.error.user.UserError
import com.example.fitfood.domain.validator.password.PasswordValidator
import javax.inject.Inject

class UserValidator @Inject constructor() {

    fun emptyName(name: String): UserError {
        return if (name.isBlank()) {
            UserError.EmptyName
        } else {
            UserError.None
        }
    }

    fun emptySurname(surname: String): UserError {
        return if (surname.isBlank()) {
            UserError.EmptySurname
        } else {
            UserError.None
        }
    }

    fun invalidEmail(email: String): UserError {
        val validEmail = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        return if (!validEmail.matches(email)) {
            UserError.InvalidEmail
        } else {
            UserError.None
        }
    }

    fun invalidPassword(password: String): PasswordError = PasswordValidator.validate(password)
}