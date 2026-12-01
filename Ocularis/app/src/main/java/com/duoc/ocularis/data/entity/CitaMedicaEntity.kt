package com.duoc.ocularis.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "citas_medicas")
data class CitaMedicaEntity(
    @PrimaryKey
    val id: String,
    val pacienteId: String,
    val especialistaId: String,
    val sucursalId: String?,
    val fechaHora: String,
    val estado: String,
    val motivo: String?,
    val actualizadoEn: String? = null
)
