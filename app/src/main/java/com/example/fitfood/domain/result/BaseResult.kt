package com.example.fitfood.domain.result

sealed class BaseResult<out T> {
    data class Success<T>(val data: T) : BaseResult<T>()
    data class Error(val exception: Exception): BaseResult<Nothing>()
}