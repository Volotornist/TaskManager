package com.example.voltornist.taskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TaskList(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun TaskList(modifier: Modifier = Modifier) {
    val tasks = listOf(
        Task(1, "Виконати лабораторну роботу", "Навчання",
            "Створити інтерфейс застосунку", false),
        Task(2, "Купити продукти", "Особисте",
            "Молоко, хліб та овочі", true),
        Task(3, "Підготуватися до занять", "Навчання",
            null, false)
    )

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(tasks, key = { it.id }) { task ->
            TaskCard(task = task)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskListPreview() {
    TaskManagerTheme {
        TaskList()
    }
}