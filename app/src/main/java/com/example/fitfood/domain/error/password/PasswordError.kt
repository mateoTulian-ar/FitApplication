package com.example.fitfood.domain.error.password

import androidx.annotation.StringRes
import com.example.fitfood.R

sealed class PasswordError(@StringRes val idErrorRes: Int) {
    // el campo password no pued ser vacío
    data object Empty : PasswordError(R.string.password_error_empty)

    // el campo password debe tener mínimo 8 caracteres
    data object TooShort : PasswordError(R.string.password_error_too_short)

    // el campo password debe de tener mínimo un número, una mayúscula y un carácter especial
    data object Complex : PasswordError(R.string.password_error_complex)
    // campo que es correcto
    data object None : PasswordError(R.string.password_error_none)

    // siempre es error hasta que sea igual al caso de éxito = None
    fun isError() = this != None

}