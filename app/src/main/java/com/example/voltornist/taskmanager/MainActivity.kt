package com.example.voltornist.taskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.voltornist.taskmanager.model.Task
import com.example.voltornist.taskmanager.ui.theme.TaskManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskManagerTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    TaskList(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun TaskList(modifier: Modifier = Modifier) {
    val tasks = remember {
        mutableStateListOf(
            Task(1, "Виконати лабораторну роботу", "Навчання",
                "Створити інтерфейс застосунку", false),
            Task(2, "Купити продукти", "Особисте",
                "Молоко, хліб та овочі", true),
            Task(3, "Підготуватися до занять", "Навчання",
                null, false)
        )
    }

    var showForm by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.task_list),
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { showForm = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.add_task))
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(tasks, key = { it.id }) { task ->
                TaskCard(task = task)
            }
        }
    }

    if (showForm) {
        AddTaskForm(
            onSave = { title, category, description ->
                tasks.add(
                    Task(
                        id = (tasks.maxOfOrNull { it.id } ?: 0) + 1,
                        title = title,
                        category = category,
                        description = description
                    )
                )
                showForm = false
            },
            onCancel = { showForm = false }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TaskListPreview() {
    TaskManagerTheme {
        TaskList()
    }
}