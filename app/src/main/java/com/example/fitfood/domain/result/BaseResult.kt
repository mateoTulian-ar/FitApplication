package com.example.fitfood.domain.result

import com.example.fitfood.domain.error.routine.RoutineException

sealed class BaseResult<out T, out E: Exception> {
    data class Success<T>(val data: T) : BaseResult<T, Nothing>()
    data class Error<E: Exception>(val exception: E): BaseResult<Nothing, E>()
}