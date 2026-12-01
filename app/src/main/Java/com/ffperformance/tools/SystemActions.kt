package com.ffperformance.tools

import android.content.Context
import android.content.Intent
import android.provider.Settings

object SystemActions {
    fun openDisplaySettings(context: Context) {
        launch(context, Settings.ACTION_DISPLAY_SETTINGS)
    }

    fun openBatterySettings(context: Context) {
        launch(context, Settings.ACTION_BATTERY_SAVER_SETTINGS)
    }

    private fun launch(context: Context, action: String) {
        try {
            context.startActivity(Intent(action).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        } catch (_: Exception) {
            context.startActivity(Intent(Settings.ACTION_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }
    }
}
