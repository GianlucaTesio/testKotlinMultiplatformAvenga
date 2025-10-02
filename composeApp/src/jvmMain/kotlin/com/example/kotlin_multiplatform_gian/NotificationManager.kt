package com.example.kotlin_multiplatform_gian

import java.awt.SystemTray
import java.awt.Toolkit
import java.awt.TrayIcon

actual class NotificationManager actual constructor() {
    actual fun showNotification(message: String) {
        try {
            if (SystemTray.isSupported()) {
                val systemTray = SystemTray.getSystemTray()
                val image = Toolkit.getDefaultToolkit().createImage("icon.png")
                val trayIcon = TrayIcon(image, "Demo KMP")
                trayIcon.isImageAutoSize = true
                trayIcon.toolTip = "Demo KMP"
                systemTray.add(trayIcon)
                
                trayIcon.displayMessage("Demo KMP", message, TrayIcon.MessageType.INFO)
            } else {
                // Fallback para sistemas sin SystemTray
                println("🖥️ Desktop Notification: $message")
            }
        } catch (e: Exception) {
            // Fallback en caso de error
            println("🖥️ Desktop Notification: $message")
        }
    }
}