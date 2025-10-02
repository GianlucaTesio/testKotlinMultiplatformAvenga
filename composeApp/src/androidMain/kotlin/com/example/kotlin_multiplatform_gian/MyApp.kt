package com.example.kotlin_multiplatform_gian

import android.app.Application

class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AppContextProvider.init(this)
    }
}