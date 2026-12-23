package com.example.fitfood.infrastructure.local.repository.user

import com.example.fitfood.domain.error.user.UserException
import com.example.fitfood.domain.model.User
import com.example.fitfood.domain.repository.user.UserRepository
import com.example.fitfood.domain.result.BaseResult
import javax.inject.Inject

class InMemoryUserRepository @Inject constructor() : UserRepository {

    override suspend fun insert(user: User): BaseResult<Unit, UserException> {
        return BaseResult.Success(Unit)
    }

}