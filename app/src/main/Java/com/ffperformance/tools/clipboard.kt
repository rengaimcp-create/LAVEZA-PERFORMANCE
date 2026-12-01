package com.ffperformance.tools

import android.content.ClipboardManager
import android.content.Context

fun android.content.Context.getClipboard(): ClipboardManager =
    getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
