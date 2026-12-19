package com.example.fitfood.domain.repository.rutina

import com.example.fitfood.domain.model.Rutina
import com.example.fitfood.domain.result.BaseResult

/**
 * CONTRATO DEL REPOSITORIO
 *
 * El dominio dice QUÉ necesita, no CÓMO se consigue*
 * Todas las funciones devuelven un BaseResult: Success con el dato o Error con un NoteException.
 * Así el ViewModel no necesita try/catch: solo mira qué tipo de resultado ha llegado.
 */
interface RutinaRepository {

    /** Devuelve todas las rutinas guardadas. */
    suspend fun getRutinas(): BaseResult<List<Rutina>>

    /**
     * Busca una rutina por su id
     */
    suspend fun getRutina(id: Int): BaseResult<Rutina>

    /**
     * Da de alta una rutina nueva. El repositorio le asigna el id
     */
    suspend fun insert(rutina: Rutina): BaseResult<Unit>

    /**
     * Guarda los cambios de una rutina que ya existe
     */
    suspend fun update(rutina: Rutina): BaseResult<Unit>

    /**
     * Borra una rutina
     */
    suspend fun delete(id: Int): BaseResult<Unit>
}