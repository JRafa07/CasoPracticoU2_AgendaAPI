package com.example.casopracticou2.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.casopracticou2.data.Task
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Switch
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    tasks: List<Task>,
    showCompleted: Boolean,
    advice: String,
    onRefreshAdvice: () -> Unit,
    onShowCompletedChange: (Boolean) -> Unit,
    onAddTask: (String) -> Unit,
    onUpdateTask: (Task) -> Unit,
    onDeleteTask: (Task) -> Unit
)
{

    var taskTitle by remember {
        mutableStateOf("")
    }

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    var selectedTask by remember {
        mutableStateOf<Task?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                start = 16.dp,
                end = 16.dp,
                top = 48.dp,
                bottom = 16.dp
            )
    )
    {

        Text(
            text = "Mis tareas",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Total de tareas: ${tasks.size}"
        )

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "💡 Consejo del día",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = advice,
                    style = MaterialTheme.typography.bodyLarge
                )

            }

        }

        Button(
            onClick = onRefreshAdvice,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Actualizar consejo")
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = taskTitle,
            onValueChange = {
                taskTitle = it
            },
            label = {
                Text("Nueva tarea")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {

                if (taskTitle.isNotBlank()) {
                    onAddTask(taskTitle.trim())
                    taskTitle = ""
                }

            }
        ) {
            Text("Agregar")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text("Mostrar tareas completadas")

            Switch(
                checked = showCompleted,
                onCheckedChange = onShowCompletedChange
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        Spacer(modifier = Modifier.height(20.dp))

        Text(

            text = "Mis tareas",

            style = MaterialTheme.typography.titleLarge

        )

        Spacer(modifier = Modifier.height(10.dp))

        if (tasks.isEmpty()) {

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(

                    text = "📭 No hay tareas registradas.",
                    modifier = Modifier.padding(15.dp)
                )
                Text(
                    text = "Agrega una para comenzar.",
                    modifier = Modifier.padding(15.dp)

                )

            }

        } else {

            LazyColumn {

                items(tasks) { task ->

                    TaskItem(

                        task = task,
                        onCheckedChange = { checked ->
                            onUpdateTask(
                                task.copy(done = checked)

                            )

                        },

                        onDelete = {
                            selectedTask = task
                            showDeleteDialog = true

                        }

                    )

                }

            }
            if (showDeleteDialog) {

                AlertDialog(

                    onDismissRequest = {
                        showDeleteDialog = false
                    },

                    title = {
                        Text("Eliminar tarea")
                    },

                    text = {
                        Text("¿Estás seguro de eliminar esta tarea?")
                    },

                    confirmButton = {

                        TextButton(

                            onClick = {

                                selectedTask?.let {
                                    onDeleteTask(it)
                                }

                                showDeleteDialog = false

                            }

                        ) {

                            Text("Eliminar")

                        }

                    },

                    dismissButton = {

                        TextButton(

                            onClick = {

                                showDeleteDialog = false

                            }

                        ) {

                            Text("Cancelar")

                        }

                    }

                )

            }

        }

    }

}