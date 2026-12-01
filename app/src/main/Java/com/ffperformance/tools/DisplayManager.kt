package com.ffperformance.tools

import android.app.Activity
import android.content.Context
import android.view.Display
import android.view.WindowManager

data class RefreshSummary(val current: String, val supported: String)

class DisplayManager(private val context: Context) {
    private fun display(): Display? {
        return if (context is Activity) context.display
        else {
            @Suppress("DEPRECATION")
            (context.getSystemService(Context.WINDOW_SERVICE) as WindowManager).defaultDisplay
        }
    }

    fun refreshSummary(): RefreshSummary {
        val d = display() ?: return RefreshSummary("Unavailable", "Unavailable")
        val current = "%.0f Hz".format(d.refreshRate)
        val supported = d.supportedModes
            .map { "%.0f".format(it.refreshRate) }
            .distinct()
            .sortedBy { it.toFloatOrNull() ?: 0f }
            .joinToString(" / ") { "$it Hz" }
        return RefreshSummary(current, supported.ifBlank { "Unavailable" })
    }

    fun requestHighestSupportedMode(): String {
        val activity = context as? Activity
            ?: return "Permintaan refresh rate tidak tersedia dari context ini."
        val d = activity.display
            ?: return "Display tidak terdeteksi."
        val best = d.supportedModes.maxByOrNull { it.refreshRate }
            ?: return "Mode refresh rate tidak tersedia."
        return try {
            val params = activity.window.attributes
            params.preferredDisplayModeId = best.modeId
            activity.window.attributes = params
            "Permintaan ${"%.0f".format(best.refreshRate)} Hz dikirim untuk jendela aplikasi. Sistem tetap menentukan mode aktual."
        } catch (_: Exception) {
            "Android menolak permintaan mode layar. Coba atur melalui Display Settings."
        }
    }
}
