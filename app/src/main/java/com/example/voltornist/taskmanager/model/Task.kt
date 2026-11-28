package com.example.voltornist.taskmanager.model

data class Task(
    val id: Int,
    val title: String,
    val category: String,
    val description: String?,
    var isCompleted: Boolean = false
)