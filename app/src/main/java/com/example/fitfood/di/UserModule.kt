package com.example.fitfood.di

import com.example.fitfood.domain.repository.user.UserRepository
import com.example.fitfood.infrastructure.local.repository.user.InMemoryUserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
abstract class UserModule {
    @Binds
    @Singleton
    abstract fun bindUserRepository(
        impl: InMemoryUserRepository
    ): UserRepository
}