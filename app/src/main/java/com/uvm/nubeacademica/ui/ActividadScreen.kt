package com.uvm.nubeacademica.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.uvm.nubeacademica.model.Actividad
import com.uvm.nubeacademica.repository.ActividadRepository

@Composable
fun ActividadScreen() {
    val repo = remember { ActividadRepository() }
    var actividades by remember { mutableStateOf<List<Actividad>>(emptyList()) }
    var seleccionada by remember { mutableStateOf<Actividad?>(null) }
    var titulo by remember { mutableStateOf("") }
    var curso by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var estado by remember { mutableStateOf("pendiente") }
    var mensaje by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        repo.escucharCambios(
            onData = { actividades = it },
            onError = { mensaje = it }
        )
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Nube Académica - Actividades", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(titulo, { titulo = it }, label = { Text("Título") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(curso, { curso = it }, label = { Text("Curso o materia") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(descripcion, { descripcion = it }, label = { Text("Descripción") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(fecha, { fecha = it }, label = { Text("Fecha de entrega") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(estado, { estado = it }, label = { Text("Estado") }, modifier = Modifier.fillMaxWidth())

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Button(onClick = {
                if (titulo.isBlank() || curso.isBlank()) {
                    mensaje = "Completa título y curso."
                } else {
                    repo.agregar(Actividad(titulo = titulo, curso = curso, descripcion = descripcion, fechaEntrega = fecha, estado = estado))
                    titulo = ""; curso = ""; descripcion = ""; fecha = ""; estado = "pendiente"; mensaje = "Actividad agregada."
                }
            }) { Text("Agregar") }

            Button(onClick = {
                val id = seleccionada?.id.orEmpty()
                repo.actualizar(id, mapOf("titulo" to titulo, "curso" to curso, "descripcion" to descripcion, "fechaEntrega" to fecha, "estado" to estado))
                mensaje = "Actividad actualizada."
            }) { Text("Actualizar") }

            Button(onClick = {
                val id = seleccionada?.id.orEmpty()
                repo.borrar(id)
                mensaje = "Actividad eliminada."
            }) { Text("Borrar") }
        }

        if (mensaje.isNotBlank()) Text(mensaje, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(12.dp))

        LazyColumn {
            items(actividades) { actividad ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                    onClick = {
                        seleccionada = actividad
                        titulo = actividad.titulo
                        curso = actividad.curso
                        descripcion = actividad.descripcion
                        fecha = actividad.fechaEntrega
                        estado = actividad.estado
                    }
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(actividad.titulo, style = MaterialTheme.typography.titleMedium)
                        Text("Curso: ${actividad.curso}")
                        Text("Estado: ${actividad.estado}")
                    }
                }
            }
        }
    }
}
