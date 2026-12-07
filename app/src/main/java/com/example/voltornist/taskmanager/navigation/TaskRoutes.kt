package com.example.voltornist.taskmanager.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object TaskListRoute : NavKey

@Serializable
data object AddTaskRoute : NavKey

@Serializable
data class TaskDetailsRoute(
    val taskId: Int
) : NavKey