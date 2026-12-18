package com.example.voltornist.taskmanager

import android.app.Application
import com.example.voltornist.taskmanager.data.AppContainer

class TaskManagerApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}