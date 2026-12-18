package com.example.voltornist.taskmanager.data

import com.example.voltornist.taskmanager.model.Task

fun TaskEntity.toTask(): Task = Task(
    id = id,
    title = title,
    category = category,
    description = description,
    isCompleted = isCompleted
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    id = id,
    title = title,
    category = category,
    description = description,
    isCompleted = isCompleted
)