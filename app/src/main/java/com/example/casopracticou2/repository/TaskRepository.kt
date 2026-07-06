package com.example.casopracticou2.repository

import com.example.casopracticou2.data.Task
import com.example.casopracticou2.database.TaskDao
import com.example.casopracticou2.preferences.PreferenceManager

class TaskRepository(

    private val taskDao: TaskDao,

    private val preferenceManager: PreferenceManager

) {

    val allTasks = taskDao.getAllTasks()

    val showCompleted = preferenceManager.showCompleted

    suspend fun insertTask(task: Task) {
        taskDao.insertTask(task)
    }

    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task)
    }

    suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task)
    }

    suspend fun setShowCompleted(show: Boolean) {
        preferenceManager.setShowCompleted(show)
    }

}