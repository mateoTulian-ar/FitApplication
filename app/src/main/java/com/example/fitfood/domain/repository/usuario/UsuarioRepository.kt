package com.example.fitfood.domain.repository.usuario

import com.example.fitfood.domain.model.Usuario
import com.example.fitfood.domain.result.BaseResult

interface UsuarioRepository {

    suspend fun insert(usuario: Usuario): BaseResult<Unit>
}