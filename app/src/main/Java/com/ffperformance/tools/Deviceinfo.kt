package com.ffperformance.tools

import android.content.Context
import android.os.Build

class DeviceInfo(private val context: Context) {
    fun modelName(): String = "${Build.MANUFACTURER} ${Build.MODEL}".trim()
    fun androidVersion(): String = "Android ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})"
}
