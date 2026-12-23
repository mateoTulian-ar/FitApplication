package com.example.fitfood.domain.repository.routine

import com.example.fitfood.domain.error.routine.RoutineException
import com.example.fitfood.domain.model.Routine
import com.example.fitfood.domain.result.BaseResult

/**
 * CONTRATO DEL REPOSITORIO
 *
 * El dominio dice QUÉ necesita, no CÓMO se consigue*
 * Todas las funciones devuelven un BaseResult: Success con el dato o Error con un NoteException.
 * Así el ViewModel no necesita try/catch: solo mira qué tipo de resultado ha llegado.
 */
interface RoutineRepository {

    /** Devuelve todas las rutinas guardadas. */
    suspend fun getRoutines(): BaseResult<List<Routine>, RoutineException>

    /**
     * Busca una rutina por su id
     */
    suspend fun getRoutine(id: Int): BaseResult<Routine, RoutineException>

    /**
     * Da de alta una rutina nueva. El repositorio le asigna el id
     */
    suspend fun insert(routine: Routine): BaseResult<Unit, RoutineException>

    /**
     * Guarda los cambios de una rutina que ya existe
     */
    suspend fun update(routine: Routine): BaseResult<Unit, RoutineException>

    /**
     * Borra una rutina
     */
    suspend fun delete(id: Int): BaseResult<Unit, RoutineException>
}