package com.example.labo4pdm.Navegation


import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.example.labo4pdm.View.AgregarTarea
import com.example.labo4pdm.View.ListarTarea
import com.example.labo4pdm.ViewModel.ViewModelTarea

@Serializable
object RutaAgregarTarea

@Serializable
object RutaListaTarea

@Composable
fun Nav(viewModelTarea: ViewModelTarea){
    val navController = rememberNavController()

    NavHost(navController, startDestination = RutaAgregarTarea) {
        composable<RutaAgregarTarea>{
            AgregarTarea(navController, viewModelTarea)
        }

        composable<RutaListaTarea>{
            ListarTarea(navController, viewModelTarea)
        }

    }
}