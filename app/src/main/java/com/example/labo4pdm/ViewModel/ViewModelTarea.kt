package com.example.labo4pdm.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.labo4pdm.data.Entities.Tarea
import com.example.labo4pdm.data.TareaDAO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.compose.runtime.MutableState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class ViewModelTarea(private val dao: TareaDAO) : ViewModel() {

    fun agregarTarea(tituloNuevo: String, descripcionNueva: String) {
        viewModelScope.launch {
            dao.insertTarea(Tarea(titulo = tituloNuevo, descripcion = descripcionNueva))
        }
    }

    val tareas: StateFlow<List<Tarea>> = dao.getTareas()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}


class ViewModelTareaFactory(private val dao: TareaDAO) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ViewModelTarea::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ViewModelTarea(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}