package com.example.voltornist.taskmanager

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.voltornist.taskmanager.model.Task
import com.example.voltornist.taskmanager.ui.screens.TaskList
import com.example.voltornist.taskmanager.ui.screens.AddTaskScreen
import com.example.voltornist.taskmanager.ui.screens.TaskDetailScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskManagerApp() {
    var tasks by rememberSaveable(
        stateSaver = listSaver<List<Task>, Any>(
            save = { list ->
                list.flatMap { task ->
                    listOf(
                        task.id,
                        task.title,
                        task.category,
                        task.description ?: "",
                        task.isCompleted
                    )
                }
            },
            restore = { list ->
                list.chunked(5).map {
                    Task(
                        id = it[0] as Int,
                        title = it[1] as String,
                        category = it[2] as String,
                        description = (it[3] as String).ifEmpty { null },
                        isCompleted = it[4] as Boolean
                    )
                }
            }
        )
    ) {
        mutableStateOf(
            listOf(
                Task(1, "Виконати лабораторну роботу",
                    "Навчання", "Створити інтерфейс застосунку", false),
                Task(2, "Купити продукти",
                    "Особисте", "Молоко, хліб та овочі", true),
                Task(3, "Підготуватися до занять",
                    "Навчання", null, false)
            )
        )
    }

    var showAddForm by rememberSaveable {
        mutableStateOf(false)
    }

    var selectedTaskId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    val selectedTask = tasks.find {
        it.id == selectedTaskId
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when {
                            showAddForm -> stringResource(R.string.add_task)
                            selectedTask != null -> "Деталі завдання"
                            else -> stringResource(R.string.task_list)
                        }
                    )
                }
            )
        },
        floatingActionButton = {
            if (!showAddForm && selectedTask == null) {
                FloatingActionButton(
                    onClick = { showAddForm = true }
                ) {
                    Text("+")
                }
            }
        }
    ) { innerPadding ->
        when {
            showAddForm -> {
                AddTaskScreen(
                    onSave = { title, category, description, isCompleted ->
                        val nextId = (tasks.maxOfOrNull { it.id } ?: 0) + 1

                        val newTask = Task(
                            id = nextId,
                            title = title,
                            category = category,
                            description = description,
                            isCompleted = isCompleted
                        )

                        tasks = tasks + newTask
                        showAddForm = false
                    },
                    onCancel = {
                        showAddForm = false
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }

            selectedTask != null -> {
                TaskDetailScreen(
                    task = selectedTask,
                    onToggleCompleted = {
                        tasks = tasks.map { task ->
                            if (task.id == selectedTask.id) {
                                task.copy(
                                    isCompleted = !task.isCompleted
                                )
                            } else {
                                task
                            }
                        }
                    },
                    onBack = {
                        selectedTaskId = null
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }

            else -> {
                TaskList(
                    tasks = tasks,
                    onTaskClick = { task ->
                        selectedTaskId = task.id
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}