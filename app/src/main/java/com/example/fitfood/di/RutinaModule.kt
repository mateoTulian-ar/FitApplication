package com.example.fitfood.di

import com.example.fitfood.domain.repository.rutina.RutinaRepository
import com.example.fitfood.infraestructure.local.repository.rutina.InMemoryRutinaRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
abstract class RutinaModule {
    @Binds
    @Singleton
    abstract fun bindRutinaRepository(
        impl: InMemoryRutinaRepository
    ): RutinaRepository
}