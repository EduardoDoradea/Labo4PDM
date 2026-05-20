package com.example.labo4pdm.Navegation


import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.serialization.Serializable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.example.labo4pdm.View.AgregarTarea
import com.example.labo4pdm.View.ListarTarea
import com.example.labo4pdm.ViewModel.GeneralViewModel

@Serializable
object RutaAgregarTarea

@Serializable
object RutaListaTarea

@Composable
fun Nav(){
    val navController = rememberNavController()
    val viewModel: GeneralViewModel = viewModel()

    NavHost(navController, startDestination = RutaAgregarTarea) {
        composable<RutaAgregarTarea>{
            AgregarTarea(navController, viewModel = viewModel)
        }

        composable<RutaListaTarea>{
            ListarTarea(navController, viewModel = viewModel)
        }

    }
}