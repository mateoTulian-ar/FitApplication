package com.example.fitfood.domain.validator.password

import com.example.fitfood.domain.error.password.PasswordError

object PasswordValidator {
    fun validate(value: String): PasswordError {
        return when {
            value.isEmpty() -> PasswordError.Empty
            value.length < 8 -> PasswordError.TooShort
            !validatePattern(value) -> PasswordError.Complex
            else -> PasswordError.None
        }
    }
}

private fun validatePattern(value: String): Boolean {
    return value.matches((Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9\\s]).+$")))
}