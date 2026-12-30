package com.activitywatcher

import android.Manifest
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import android.provider.Settings

data class VortexAccessStatus(
    val notifications: Boolean,
    val sms: Boolean,
    val calls: Boolean,
    val phoneState: Boolean
) {
    val ready: Boolean
        get() = notifications && sms && calls && phoneState
}

object VortexConnect {

    fun checkAccess(context: Context): VortexAccessStatus {

        val notificationComponent = ComponentName(
            context,
            NotifListener::class.java
        ).flattenToString()

        val enabledListeners = Settings.Secure.getString(
            context.contentResolver,
            Settings.Secure.ENABLED_NOTIFICATION_LISTENERS
        ) ?: ""

        val notificationAccess = enabledListeners
            .split(":")
            .any { it.equals(notificationComponent, ignoreCase = true) }

        fun granted(permission: String): Boolean {
            return context.checkSelfPermission(permission) ==
                PackageManager.PERMISSION_GRANTED
        }

        return VortexAccessStatus(
            notifications = notificationAccess,
            sms = granted(Manifest.permission.READ_SMS) &&
                  granted(Manifest.permission.RECEIVE_SMS),
            calls = granted(Manifest.permission.READ_CALL_LOG),
            phoneState = granted(Manifest.permission.READ_PHONE_STATE)
        )
    }
}
