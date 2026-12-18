package com.example.voltornist.taskmanager.data

import androidx.room3.Database
import androidx.room3.RoomDatabase

@Database(
    entities = [TaskEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TaskDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao
}