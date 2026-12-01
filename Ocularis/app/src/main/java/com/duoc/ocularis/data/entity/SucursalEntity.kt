package com.duoc.ocularis.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sucursales")
data class SucursalEntity(
    @PrimaryKey
    val id: String,
    val nombre: String,
    val direccion: String,
    val telefono: String?,
    val actualizadoEn: String? = null
)
