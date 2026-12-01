package com.duoc.ocularis.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.duoc.ocularis.data.entity.CitaMedicaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CitaMedicaDao {
    @Query("SELECT * FROM citas_medicas")
    fun getAllCitas(): Flow<List<CitaMedicaEntity>>

    @Query("SELECT * FROM citas_medicas WHERE pacienteId = :pacienteId")
    fun getCitasByPaciente(pacienteId: String): Flow<List<CitaMedicaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCita(cita: CitaMedicaEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(citas: List<CitaMedicaEntity>)
}
