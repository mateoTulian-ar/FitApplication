package com.example.fitfood.domain.result

import com.example.fitfood.domain.error.rutina.RutinaException

sealed class BaseResult<out T> {
    data class Success<T>(val data: T) : BaseResult<T>()
    data class Error(val exception: RutinaException): BaseResult<Nothing>()
}