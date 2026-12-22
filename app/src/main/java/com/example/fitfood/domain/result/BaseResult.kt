package com.example.fitfood.domain.result

import com.example.fitfood.domain.error.routine.RoutineException

sealed class BaseResult<out T> {
    data class Success<T>(val data: T) : BaseResult<T>()
    data class Error(val exception: RoutineException): BaseResult<Nothing>()
}