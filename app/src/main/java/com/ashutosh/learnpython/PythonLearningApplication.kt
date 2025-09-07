package com.ashutosh.learnpython

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class PythonLearningApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        // Initialize app-level components here
    }
}
