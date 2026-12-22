package com.example.fitfood.di

import com.example.fitfood.domain.repository.routine.RoutineRepository
import com.example.fitfood.infrastructure.local.repository.routine.InMemoryRoutineRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
abstract class RoutineModule {
    @Binds
    @Singleton
    abstract fun bindRoutineRepository(
        impl: InMemoryRoutineRepository
    ): RoutineRepository
}