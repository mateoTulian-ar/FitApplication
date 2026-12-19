package com.example.fitfood.di

import com.example.fitfood.domain.repository.rutina.RutinaRepository
import com.example.fitfood.domain.repository.usuario.UsuarioRepository
import com.example.fitfood.infraestructure.local.repository.rutina.InMemoryRutinaRepository
import com.example.fitfood.infraestructure.local.repository.usuario.InMemoryUsuarioRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
abstract class UsuarioModule {
    @Binds
    @Singleton
    abstract fun bindRutinaRepository(
        impl: InMemoryUsuarioRepository
    ): UsuarioRepository
}