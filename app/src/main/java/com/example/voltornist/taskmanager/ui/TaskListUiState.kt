package com.example.voltornist.taskmanager.ui

import com.example.voltornist.taskmanager.model.Task

data class TaskListUiState(
    val tasks: List<Task> = emptyList()
)