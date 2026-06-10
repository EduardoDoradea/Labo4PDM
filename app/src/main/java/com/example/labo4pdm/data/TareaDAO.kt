package com.example.labo4pdm.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.labo4pdm.data.Entities.Tarea
import kotlinx.coroutines.flow.Flow

@Dao
interface TareaDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTarea(tarea: Tarea)

    @Query("SELECT * FROM Tarea")
    fun getTareas(): Flow<List<Tarea>>
}