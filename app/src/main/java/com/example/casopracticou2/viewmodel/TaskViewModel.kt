package com.example.casopracticou2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.casopracticou2.data.Task
import com.example.casopracticou2.repository.TaskRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.casopracticou2.network.AdviceRepository

class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    private val adviceRepository = AdviceRepository()

    val tasks = repository.allTasks

    val showCompleted = repository.showCompleted

    var advice by mutableStateOf("Cargando consejo...")
        private set


    init {
        loadAdvice()
    }

    fun loadAdvice() {

        viewModelScope.launch {

            advice = adviceRepository.getAdvice()

        }

    }

    fun addTask(title: String) {

        val cleanTitle = title.trim()

        if (cleanTitle.isBlank()) return

        viewModelScope.launch {
            repository.insertTask(
                Task(title = cleanTitle)
            )

        }

    }

    fun updateTask(task: Task) {

        viewModelScope.launch {
            repository.updateTask(task)
        }
    }

    fun deleteTask(task: Task) {

        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }

    fun setShowCompleted(show: Boolean) {

        viewModelScope.launch {
            repository.setShowCompleted(show)

        }

    }

}