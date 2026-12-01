package com.duoc.ocularis.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recetas_medicas")
data class RecetaMedicaEntity(
    @PrimaryKey
    val id: String,
    val consultaId: String,
    val medicamento: String,
    val dosis: String,
    val frecuencia: String,
    val duracion: String?,
    val actualizadoEn: String? = null
)
