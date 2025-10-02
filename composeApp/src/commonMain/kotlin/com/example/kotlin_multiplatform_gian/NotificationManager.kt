package com.example.kotlin_multiplatform_gian

expect class NotificationManager() {
    fun showNotification(message: String)
}

class ReminderService(
    private val notificationManager: NotificationManager
) {
    fun remindUser() {
        notificationManager.showNotification("⏰ Recordatorio: ¡Volvé a usar la app!")
    }
}