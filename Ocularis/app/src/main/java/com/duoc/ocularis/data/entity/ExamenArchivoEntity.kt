package com.duoc.ocularis.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "examen_archivos")
data class ExamenArchivoEntity(
    @PrimaryKey
    val id: String,
    val examenId: String,
    val nombreArchivo: String,
    val urlStorage: String,
    val tipoMime: String?,
    val tamanioBytes: Long?,
    val actualizadoEn: String? = null
)
