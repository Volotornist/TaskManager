package com.example.voltornist.taskmanager.data

import android.content.Context

class AppContainer(context: Context) {

    private val database =
        DatabaseProvider.getDatabase(context)

    val taskRepository: TaskRepository =
        TaskRepository(database.taskDao())
}