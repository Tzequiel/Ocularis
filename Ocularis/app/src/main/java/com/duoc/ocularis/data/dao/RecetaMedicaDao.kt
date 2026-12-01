package com.duoc.ocularis.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.duoc.ocularis.data.entity.RecetaMedicaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RecetaMedicaDao {
    @Query("SELECT * FROM recetas_medicas WHERE consultaId = :consultaId")
    fun getRecetasByConsulta(consultaId: String): Flow<List<RecetaMedicaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReceta(receta: RecetaMedicaEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(recetas: List<RecetaMedicaEntity>)
}
