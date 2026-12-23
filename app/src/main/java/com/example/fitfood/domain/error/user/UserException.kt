package com.example.fitfood.domain.error.user

sealed class UserException(message: String): Exception(message) {
    class Duplicate: UserException("El usuario está duplicada")

    class UserNotFound: UserException("El usuario no existe")
}