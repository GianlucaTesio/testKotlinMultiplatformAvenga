package com.example.kotlin_multiplatform_gian

class Greeting {
    fun greet(): String {
        val platform = getPlatform()
        return "Hello from ${platform.name}!"
    }
}