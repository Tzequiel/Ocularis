package com.duoc.ocularis.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.duoc.ocularis.data.entity.ExamenArchivoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExamenArchivoDao {
    @Query("SELECT * FROM examen_archivos WHERE examenId = :examenId")
    fun getArchivosByExamen(examenId: String): Flow<List<ExamenArchivoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArchivo(archivo: ExamenArchivoEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(archivos: List<ExamenArchivoEntity>)
}
