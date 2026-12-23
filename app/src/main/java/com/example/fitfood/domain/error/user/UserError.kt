package com.example.fitfood.domain.error.user

sealed class UserError() {
    data object None : UserError()

    fun isError() = this != None

    data object EmptyName : UserError()
    data object EmptySurname : UserError()
    data object InvalidEmail : UserError()

    data object InvalidPassword: UserError()
}