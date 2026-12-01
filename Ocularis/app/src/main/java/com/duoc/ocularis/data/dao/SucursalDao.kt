package com.duoc.ocularis.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.duoc.ocularis.data.entity.SucursalEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SucursalDao {
    @Query("SELECT * FROM sucursales")
    fun getAllSucursales(): Flow<List<SucursalEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSucursal(sucursal: SucursalEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(sucursales: List<SucursalEntity>)
}
