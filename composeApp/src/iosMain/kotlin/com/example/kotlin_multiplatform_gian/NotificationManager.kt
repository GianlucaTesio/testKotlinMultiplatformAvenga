package com.example.kotlin_multiplatform_gian

import kotlinx.datetime.Clock
import platform.UserNotifications.*

actual class NotificationManager actual constructor() {
    actual fun showNotification(message: String) {
        println("🔍 iOS: Iniciando proceso de notificación")
        val center = UNUserNotificationCenter.currentNotificationCenter()

        center.requestAuthorizationWithOptions(
            UNAuthorizationOptionAlert or UNAuthorizationOptionSound or UNAuthorizationOptionBadge
        ) { granted, error ->
            println("🔍 iOS: Permisos granted=$granted, error=$error")
            if (granted) {
                val content = UNMutableNotificationContent().apply {
                    setTitle("Demo KMP")
                    setBody(message)
                    setSound(UNNotificationSound.defaultSound())
                }

                val trigger = UNTimeIntervalNotificationTrigger.triggerWithTimeInterval(
                    2.0,
                    false
                )
                val request = UNNotificationRequest.requestWithIdentifier(
                    "demo_notification_${Clock.System.now().toEpochMilliseconds()}",
                    content,
                    trigger
                )

                center.addNotificationRequest(request) { error ->
                    if (error != null) {
                        println("❌ iOS: Error al programar notificación: $error")
                    } else {
                        println("✅ iOS: Notificación programada correctamente")
                    }
                }
            } else {
                println("❌ iOS: Notificaciones no permitidas: $error")
            }
        }
    }
}