package com.example.kotlin_multiplatform_gian

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Kotlin_multiplatform_gian",
    ) {
        App()
    }
}