package com.example.fitfood.infraestructure.local.repository.usuario

import com.example.fitfood.domain.model.Usuario
import com.example.fitfood.domain.repository.usuario.UsuarioRepository
import com.example.fitfood.domain.result.BaseResult
import javax.inject.Inject

class InMemoryUsuarioRepository @Inject constructor() : UsuarioRepository {

    override suspend fun insert(usuario: Usuario): BaseResult<Unit> {
        return BaseResult.Success(Unit)
    }

}