package com.example.voltornist.taskmanager.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.voltornist.taskmanager.data.DatabaseProvider
import com.example.voltornist.taskmanager.data.TaskRepository
import com.example.voltornist.taskmanager.model.Task
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = TaskRepository(
        DatabaseProvider.getDatabase(application).taskDao()
    )

    val uiState: StateFlow<TaskListUiState> =
        repository.tasks
            .map { tasks -> TaskListUiState(tasks = tasks) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = TaskListUiState()
            )

    fun addTask(
        title: String,
        category: String,
        description: String?,
        isCompleted: Boolean
    ) {
        viewModelScope.launch {
            repository.addTask(
                Task(
                    id = 0,
                    title = title,
                    category = category,
                    description = description,
                    isCompleted = isCompleted
                )
            )
        }
    }

    fun toggleCompleted(taskId: Int) {
        viewModelScope.launch {
            val task = uiState.value.tasks.find {
                it.id == taskId
            }

            if (task != null) {
                repository.updateTask(
                    task.copy(isCompleted = !task.isCompleted)
                )
            }
        }
    }
}