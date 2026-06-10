package com.example.labo4pdm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.labo4pdm.Navegation.Nav
import com.example.labo4pdm.ViewModel.ViewModelTarea
import com.example.labo4pdm.ViewModel.ViewModelTareaFactory
import com.example.labo4pdm.data.AppDatabase
import com.example.labo4pdm.ui.theme.Labo4PDMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Labo4PDMTheme {
                val baseDeDatos = AppDatabase.getDatabase(applicationContext)

                // ViewModel Libros
                val tareaDAO = baseDeDatos.tareaDao()
                val tareaFactory = ViewModelTareaFactory(tareaDAO)
                val tareaVm: ViewModelTarea = viewModel(factory = tareaFactory)

                Nav(tareaVm)
            }
        }
    }
}

