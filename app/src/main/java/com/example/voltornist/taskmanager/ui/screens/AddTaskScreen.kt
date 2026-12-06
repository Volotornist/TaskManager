package com.example.voltornist.taskmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddTaskScreen(
    onSave: (String, String, String?, Boolean) -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    var title by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }
    var isCompleted by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(
            onClick = {
                title = ""
                category = ""
                description = ""
                isCompleted = false
            }
        ) {
            Text("Очистити форму")
        }

        AddTaskForm(
            title = title,
            category = category,
            description = description,
            isCompleted = isCompleted,
            onTitleChange = { title = it },
            onCategoryChange = { category = it },
            onDescriptionChange = { description = it },
            onCompletedChange = { isCompleted = it },
            onSave = {
                onSave(
                    title.trim(),
                    category.trim(),
                    description.trim().takeIf { it.isNotEmpty() },
                    isCompleted
                )
            },
            onCancel = onCancel,
            modifier = Modifier.weight(1f)
        )
    }
}