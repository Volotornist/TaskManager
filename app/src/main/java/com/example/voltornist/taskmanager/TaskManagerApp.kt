package com.example.voltornist.taskmanager

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.voltornist.taskmanager.model.Task
import com.example.voltornist.taskmanager.ui.screens.TaskList
import com.example.voltornist.taskmanager.ui.screens.AddTaskForm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskManagerApp() {
    var tasks by remember {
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

    var showAddForm by remember {
        mutableStateOf(false)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(
                            if (showAddForm) R.string.add_task
                            else R.string.task_list
                        )
                    )
                }
            )
        },
        floatingActionButton = {
            if (!showAddForm) {
                FloatingActionButton(
                    onClick = { showAddForm = true }
                ) {
                    Text("+")
                }
            }
        }
    ) { innerPadding ->
        if (!showAddForm) {
            TaskList(
                tasks = tasks,
                modifier = Modifier.padding(innerPadding)
            )
        } else {
            AddTaskForm(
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
    }
}

