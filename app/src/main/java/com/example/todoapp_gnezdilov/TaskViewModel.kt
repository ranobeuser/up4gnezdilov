package com.example.todoapp_gnezdilov

import android.app.Application
import androidx.lifecycle.*
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {
    private val taskDao = TaskDatabase.getDatabase(application).taskDao()
    val tasks: LiveData<List<Task>> = taskDao.getAllTasks().asLiveData()

    fun addTask(title: String, desc: String, diff: String) {
        viewModelScope.launch {
            taskDao.insert(Task(title = title, description = desc, difficulty = diff))
        }
    }

    fun toggleTask(task: Task, isCompleted: Boolean) {
        viewModelScope.launch {
            taskDao.update(task.copy(isCompleted = isCompleted))
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            taskDao.delete(task)
        }
    }
}