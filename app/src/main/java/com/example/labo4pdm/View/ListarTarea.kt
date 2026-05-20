package com.example.labo4pdm.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.labo4pdm.Model.Tarea
import com.example.labo4pdm.Navegation.RutaListaTarea
import com.example.labo4pdm.ViewModel.GeneralViewModel


@Composable
fun ListarTarea(navController: NavHostController, viewModel: GeneralViewModel) {
    val tareas = viewModel.tareas.collectAsState()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .background(Color.DarkGray)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                "Lista de Tareas ",
                fontSize = 32.sp,
                color = Color.White,
                modifier = Modifier.padding(14.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(modifier = Modifier.padding(paddingValues)) {
                items(tareas.value) { tarea ->
                    //Componente que es una card
                    Text(
                        "Titulo de la tarea: " + tarea.titulo  +
                                "\nDescripcion de la tarea: " + tarea.descripcion +
                                "\nFecha de creacion" + tarea.finFecha +
                                "\nSe realizo la tarea: " + tarea.estaCompleto,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }

            Button(
                onClick = {
                    navController.popBackStack()
                },
                modifier = Modifier
                    .width(250.dp)
            ) {
                Text("Ventana Agregar Tarea")
            }
        }
    }
}