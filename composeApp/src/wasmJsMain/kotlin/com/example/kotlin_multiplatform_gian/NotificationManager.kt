package com.example.kotlin_multiplatform_gian

actual class NotificationManager actual constructor() {
    actual fun showNotification(message: String) {
        // Para WASM, usamos println que funciona en todas las plataformas
        println("🌐 WASM Notification: $message")

        // Si quisieras usar Web Notifications API en el futuro:
        // Necesitarías usar kotlin.js.js() o external functions
    }
}