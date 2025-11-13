package com.example.taskboardapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class TaskAplication: Application() {
    override fun onCreate() {
        super.onCreate()
    }
}