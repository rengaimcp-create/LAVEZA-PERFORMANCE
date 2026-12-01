package com.ffperformance.tools

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import com.ffperformance.tools.ui.FFTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FFTheme {
                PerformanceDashboard(
                    displayManager = DisplayManager(this),
                    deviceInfo = DeviceInfo(this),
                    onOpenDisplaySettings = { SystemActions.openDisplaySettings(this) },
                    onOpenBatterySettings = { SystemActions.openBatterySettings(this) }
                )
            }
        }
    }
}

@Composable
private fun PerformanceDashboard(
    displayManager: DisplayManager,
    deviceInfo: DeviceInfo,
    onOpenDisplaySettings: () -> Unit,
    onOpenBatterySettings: () -> Unit
) {
    val context = LocalContext.current
    var x by remember { mutableFloatStateOf(72f) }
    var y by remember { mutableFloatStateOf(68f) }
    var drag by remember { mutableFloatStateOf(75f) }
    var mode by remember { mutableStateOf("BALANCED") }
    var message by remember { mutableStateOf("Preset siap digunakan sebagai referensi manual.") }
    var refreshInfo by remember { mutableStateOf(displayManager.refreshSummary()) }

    val profiles = mapOf(
        "LOW" to Triple(42f, 38f, 45f),
        "NORMAL" to Triple(58f, 54f, 60f),
        "BALANCED" to Triple(72f, 68f, 75f),
        "ULTRA" to Triple(84f, 80f, 86f),
        "ULTRA HARD" to Triple(94f, 91f, 96f)
    )

    Surface(color = Color(0xFF080D16), modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text("FF PERFORMANCE", color = Color(0xFF40E5FF), fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Text("TOOLS", color = Color.White, fontSize = 38.sp, fontWeight = FontWeight.Black)
                Text("DEVICE UTILITY • VERSION 2.0", color = Color(0xFF91A2B9), fontSize = 10.sp, letterSpacing = 1.5.sp)
            }

            SectionCard("DEVICE DISPLAY") {
                InfoLine("Device", deviceInfo.modelName())
                InfoLine("Android", deviceInfo.androidVersion())
                InfoLine("Current refresh rate", refreshInfo.current)
                InfoLine("Supported modes", refreshInfo.supported)
                Button(
                    onClick = {
                        val result = displayManager.requestHighestSupportedMode()
                        refreshInfo = displayManager.refreshSummary()
                        message = result
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF123747))
                ) { Text("REQUEST HIGHEST SUPPORTED REFRESH RATE", color = Color(0xFF40E5FF), fontSize = 10.sp) }
                OutlinedButton(onClick = onOpenDisplaySettings, modifier = Modifier.fillMaxWidth()) {
                    Text("OPEN DISPLAY SETTINGS")
                }
                Text(
                    "Permintaan refresh rate hanya berlaku jika Android dan hardware mengizinkannya. Mode layar dapat tetap dibatasi oleh sistem, aplikasi, suhu, atau kebijakan baterai.",
                    color = Color(0xFF8797AD), fontSize = 10.sp, lineHeight = 15.sp
                )
            }

            SectionCard("SENSITIVITY CONTROL") {
                ValueSlider("SENSITIVITY X", x, { x = it; mode = "CUSTOM" })
                ValueSlider("SENSITIVITY Y", y, { y = it; mode = "CUSTOM" })
                ValueSlider("DRAG PRECISION", drag, { drag = it; mode = "CUSTOM" })
            }

            SectionCard("SMART SENSI MODE") {
                listOf("LOW", "NORMAL", "BALANCED", "ULTRA", "ULTRA HARD").chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        row.forEach { name ->
                            val selected = mode == name
                            Button(
                                onClick = {
                                    val p = profiles.getValue(name)
                                    x = p.first; y = p.second; drag = p.third
                                    mode = name
                                    message = "$name profile diterapkan ke preview."
                                },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (selected) Color(0xFF164456) else Color(0xFF172131)
                                ),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(name, fontSize = 9.sp, color = if (selected) Color(0xFF40E5FF) else Color.White)
                            }
                        }
                        if (row.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
                Text("Mode hanya mengubah preset di aplikasi. Tidak mengubah nilai sensitivitas internal Free Fire.", color = Color(0xFF8797AD), fontSize = 10.sp)
            }

            SectionCard("PERFORMANCE SHORTCUTS") {
                Text("Buka pengaturan sistem yang tersedia untuk perangkatmu. Aplikasi tidak mematikan proses lain atau mengubah konfigurasi game secara paksa.", color = Color(0xFF9AAAC0), fontSize = 11.sp, lineHeight = 16.sp)
                OutlinedButton(onClick = onOpenBatterySettings, modifier = Modifier.fillMaxWidth()) {
                    Text("OPEN BATTERY / POWER SETTINGS")
                }
                OutlinedButton(onClick = onOpenDisplaySettings, modifier = Modifier.fillMaxWidth()) {
                    Text("OPEN SCREEN SETTINGS")
                }
            }

            SectionCard("PRESET PREVIEW") {
                InfoLine("Mode", mode)
                InfoLine("Sensitivity X", x.toInt().toString())
                InfoLine("Sensitivity Y", y.toInt().toString())
                InfoLine("Drag Precision", drag.toInt().toString())
                Button(
                    onClick = {
                        val clip = android.content.ClipData.newPlainText(
                            "FF preset",
                            "FF PERFORMANCE PRESET\\nMode: $mode\\nSensitivity X: ${x.toInt()}\\nSensitivity Y: ${y.toInt()}\\nDrag Precision: ${drag.toInt()}"
                        )
                        val clipboard = context.getClipboard()
                        clipboard.setPrimaryClip(clip)
                        message = "Preset disalin ke clipboard."
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF40E5FF))
                ) { Text("COPY PRESET", color = Color(0xFF071018), fontWeight = FontWeight.Bold) }
                Text(message, color = Color(0xFF58E6A2), fontSize = 11.sp)
            }

            Text(
                "Catatan: aplikasi ini tidak dapat meningkatkan kemampuan fisik panel sentuh atau mengubah touch sampling rate tersembunyi. Tidak ada auto-aim, injeksi game, root, atau modifikasi file Free Fire.",
                color = Color(0xFF74849A), fontSize = 10.sp, lineHeight = 15.sp,
                modifier = Modifier.padding(bottom = 20.dp)
            )
        }
    }
}

@Composable
private fun SectionCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF111B2A)),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(11.dp)) {
            Text(title, color = Color(0xFF40E5FF), fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
            content()
        }
    }
}

@Composable
private fun InfoLine(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Color(0xFF91A2B9), fontSize = 11.sp)
        Text(value, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun ValueSlider(label: String, value: Float, onValue: (Float) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, color = Color(0xFFE4ECF8), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Text(value.toInt().toString(), color = Color(0xFF40E5FF), fontWeight = FontWeight.Bold)
        }
        Slider(value = value, onValueChange = onValue, valueRange = 1f..100f, colors = SliderDefaults.colors(
            thumbColor = Color(0xFF40E5FF), activeTrackColor = Color(0xFF40E5FF), inactiveTrackColor = Color(0xFF34445B)
        ))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("1", color = Color(0xFF71829A), fontSize = 9.sp)
            Text("100", color = Color(0xFF71829A), fontSize = 9.sp)
        }
    }
}

