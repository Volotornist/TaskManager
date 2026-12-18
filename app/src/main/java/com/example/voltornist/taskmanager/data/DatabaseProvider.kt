package com.example.voltornist.taskmanager.data

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver

object DatabaseProvider {

    @Volatile
    private var database: TaskDatabase? = null

    fun getDatabase(context: Context): TaskDatabase {
        return database ?: synchronized(this) {
            database ?: Room.databaseBuilder<TaskDatabase>(
                context = context.applicationContext,
                name = "tasks.db"
            )
                .setDriver(AndroidSQLiteDriver())
                .build()
                .also { database = it }
        }
    }
}