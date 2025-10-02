package com.example.kotlin_multiplatform_gian

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform