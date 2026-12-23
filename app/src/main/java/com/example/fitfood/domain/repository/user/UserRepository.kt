package com.example.fitfood.domain.repository.user

import com.example.fitfood.domain.error.user.UserException
import com.example.fitfood.domain.model.User
import com.example.fitfood.domain.result.BaseResult

interface UserRepository {

    suspend fun insert(user: User): BaseResult<Unit, UserException>
}