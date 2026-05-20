package com.example.labo4pdm.Model

import java.util.Date

data class Tarea (
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val finFecha: Date = Date(),
    val estaCompleto: Boolean = false
)
