package com.example.labo4pdm.ViewModel

import androidx.lifecycle.ViewModel
import com.example.labo4pdm.Model.Tarea
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class GeneralViewModel: ViewModel() {
    private val _tasks = MutableStateFlow<MutableList<Tarea>>(mutableListOf())
    val tareas = _tasks.asStateFlow()

    fun agregarTarea(tarea: Tarea) {
        _tasks.value = _tasks.value.toMutableList().apply { add(tarea) }
    }

}