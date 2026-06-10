package com.example.labo4pdm.data.Entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "Tarea")
data class Tarea(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val titulo: String,
    val descripcion: String,
    val fechaEntrega: Long = System.currentTimeMillis(),
    val estaCompleto: Boolean = false
)