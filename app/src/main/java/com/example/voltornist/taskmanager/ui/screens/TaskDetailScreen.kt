package com.example.voltornist.taskmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.voltornist.taskmanager.model.Task

@Composable
fun TaskDetailScreen(
    task: Task,
    onToggleCompleted: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = task.title,
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Категорія: ${task.category}")

        Text("Опис: ${task.description ?: "Відсутній"}")

        Text(
            text = if (task.isCompleted)
                "Статус: Виконано"
            else
                "Статус: Не виконано"
        )

        Button(
            onClick = onToggleCompleted,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (task.isCompleted)
                    "Позначити як невиконане"
                else
                    "Позначити як виконане"
            )
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Назад")
        }
    }
}