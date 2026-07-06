package com.example.casopracticou2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.casopracticou2.database.DatabaseProvider
import com.example.casopracticou2.repository.TaskRepository
import com.example.casopracticou2.ui.HomeScreen
import com.example.casopracticou2.ui.theme.CasoPracticoU2Theme
import com.example.casopracticou2.viewmodel.TaskViewModel
import com.example.casopracticou2.viewmodel.TaskViewModelFactory
import com.example.casopracticou2.preferences.PreferenceManager

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val database = DatabaseProvider.getDatabase(this)

        val preferenceManager = PreferenceManager(this)

        val repository = TaskRepository(
            database.taskDao(),
            preferenceManager
        )

        setContent {

            CasoPracticoU2Theme {

                val viewModel: TaskViewModel = viewModel(
                    factory = TaskViewModelFactory(repository)
                )

                val tasks by viewModel.tasks.collectAsStateWithLifecycle(
                    initialValue = emptyList()
                )

                val showCompleted by viewModel.showCompleted.collectAsStateWithLifecycle(
                    initialValue = true
                )

                val filteredTasks = if (showCompleted) {
                    tasks
                } else {
                    tasks.filter { !it.done }
                }

                HomeScreen(
                    tasks = filteredTasks,
                    showCompleted = showCompleted,
                    advice = viewModel.advice,
                    onShowCompletedChange = viewModel::setShowCompleted,
                    onRefreshAdvice = viewModel::loadAdvice,
                    onAddTask = viewModel::addTask,
                    onUpdateTask = viewModel::updateTask,
                    onDeleteTask = viewModel::deleteTask
                )
            }
        }
    }
}