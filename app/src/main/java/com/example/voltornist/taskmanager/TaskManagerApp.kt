package com.example.voltornist.taskmanager

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.voltornist.taskmanager.model.Task
import com.example.voltornist.taskmanager.navigation.*
import com.example.voltornist.taskmanager.ui.screens.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskManagerApp() {
    var tasks by remember {
        mutableStateOf(
            listOf(
                Task(
                    1,
                    "Виконати лабораторну роботу",
                    "Навчання",
                    "Створити інтерфейс застосунку",
                    false
                ),
                Task(
                    2,
                    "Купити продукти",
                    "Особисте",
                    "Молоко, хліб та овочі",
                    true
                ),
                Task(
                    3,
                    "Підготуватися до занять",
                    "Навчання",
                    null,
                    false
                )
            )
        )
    }

    val backStack = rememberNavBackStack(TaskListRoute)

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        entryProvider = entryProvider {
            entry<TaskListRoute> {
                TaskListScreen(
                    tasks = tasks,
                    onAddTask = {
                        backStack.add(AddTaskRoute)
                    },
                    onTaskClick = { taskId ->
                        backStack.add(TaskDetailsRoute(taskId))
                    }
                )
            }

            entry<AddTaskRoute> {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {
                                Text(stringResource(R.string.add_task))
                            }
                        )
                    }
                ) { innerPadding ->
                    AddTaskScreen(
                        onSave = { title, category, description, isCompleted ->
                            val nextId =
                                (tasks.maxOfOrNull { it.id } ?: 0) + 1

                            tasks = tasks + Task(
                                id = nextId,
                                title = title,
                                category = category,
                                description = description,
                                isCompleted = isCompleted
                            )

                            backStack.removeLastOrNull()
                        },
                        onCancel = {
                            backStack.removeLastOrNull()
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }

            entry<TaskDetailsRoute> { route ->
                val selectedTask = tasks.find {
                    it.id == route.taskId
                }

                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {
                                Text("Деталі завдання")
                            }
                        )
                    }
                ) { innerPadding ->
                    if (selectedTask != null) {
                        TaskDetailScreen(
                            task = selectedTask,
                            onToggleCompleted = {
                                tasks = tasks.map { task ->
                                    if (task.id == route.taskId) {
                                        task.copy(
                                            isCompleted = !task.isCompleted
                                        )
                                    } else {
                                        task
                                    }
                                }
                            },
                            onBack = {
                                backStack.removeLastOrNull()
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        Column(
                            modifier = Modifier.padding(innerPadding)
                        ) {
                            Text("Завдання не знайдено")
                            Button(
                                onClick = {
                                    backStack.removeLastOrNull()
                                }
                            ) {
                                Text("Назад")
                            }
                        }
                    }
                }
            }
        }
    )
}