package com.example.labo4pdm.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun AgregarTarea(navController: NavHostController, viewModel: GeneralViewModel) {

    val tareas = viewModel.tareas.collectAsState()

    var nuevoTitulo by remember { mutableStateOf("") }
    var nuevaDescripcion by remember { mutableStateOf("") }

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
                "Agregar Tarea ",
                fontSize = 32.sp,
                color = Color.White,
                modifier = Modifier.padding(14.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            TextField(
                value = nuevoTitulo,
                onValueChange = { nuevoTitulo = it },
                label = { Text("Titulo de la tarea...") }
            )

            Spacer(modifier = Modifier.height(12.dp))

            TextField(
                value = nuevaDescripcion,
                onValueChange = { nuevaDescripcion = it },
                label = { Text("Descripcion de la tarea...") }
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {

                    val nuevaTarea = Tarea(
                        id = tareas.value.size + 1,
                        titulo = nuevoTitulo,
                        descripcion = nuevaDescripcion
                    )

                    viewModel.agregarTarea(nuevaTarea)

                    nuevoTitulo = ""
                    nuevaDescripcion = ""
                },
                modifier = Modifier
                    .width(250.dp)
            ) {
                Text("Guardar Tarea")
            }

            Button(
                onClick = {
                    navController.navigate(RutaListaTarea)
                },
                modifier = Modifier
                    .width(250.dp)
            ) {
                Text("Ventana Listar Tareas")
            }
        }
    }
}