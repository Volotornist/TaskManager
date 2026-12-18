package com.example.voltornist.taskmanager

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.voltornist.taskmanager.navigation.*
import com.example.voltornist.taskmanager.ui.TaskViewModel
import com.example.voltornist.taskmanager.ui.screens.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskManagerApp(
    taskViewModel: TaskViewModel = viewModel()
) {
    val uiState by taskViewModel.uiState.collectAsStateWithLifecycle()
    val tasks = uiState.tasks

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
                            taskViewModel.addTask(
                                title,
                                category,
                                description,
                                isCompleted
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
                                taskViewModel.toggleCompleted(route.taskId)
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