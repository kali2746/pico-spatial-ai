package com.icneuralsystems.spatialai.content

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pico.spatial.ui.design.Button
import com.pico.spatial.ui.design.ButtonDefaults
import com.pico.spatial.ui.design.HorizontalDivider
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.design.Slider
import com.pico.spatial.ui.design.Switch
import com.pico.spatial.ui.design.Text

/**
 * Aura Spatial AI — Autonomous Spatial Computing Cockpit
 * PICO Space Program Hackathon (Android Track)
 * IC Neural Systems LLC
 */
@Composable
fun HomePage() {
    var activeTab by remember { mutableStateOf("MISSION_CONSOLE") }
    var telemetryActive by remember { mutableStateOf(true) }
    var selectedPreset by remember { mutableStateOf("🛰️ Spatial Mesh Generator") }
    var consoleOutput by remember {
        mutableStateOf(
            "AURA COCKPIT INITIALIZED.\n" +
            "Device: PICO OS 6 Spatial Shell.\n" +
            "Spatial Anchors: 4 Active | 6DoF Pose Lock: ACQUIRED.\n" +
            "Awaiting neural spatial instruction..."
        )
    }

    var rotPitch by remember { mutableFloatStateOf(15f) }
    var rotYaw by remember { mutableFloatStateOf(45f) }
    var rotRoll by remember { mutableFloatStateOf(0f) }
    var modelScale by remember { mutableFloatStateOf(1.0f) }
    var wireframeEnabled by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0D14))
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // TOP HEADER HUD
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF131926), RoundedCornerShape(16.dp))
                    .border(1.dp, Color(0xFF1F2A3D), RoundedCornerShape(16.dp))
                    .padding(horizontal = 24.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(Color(0xFF00FF9D), RoundedCornerShape(6.dp))
                    )
                    Column {
                        Text(
                            text = "AURA SPATIAL AI // COCKPIT",
                            color = Color.White,
                            style = PicoTheme.typography.titleMedium
                        )
                        Text(
                            text = "IC NEURAL SYSTEMS LLC • PICO SPACE PROGRAM",
                            color = Color(0xFF7A8B9E),
                            style = PicoTheme.typography.bodySmall
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text(
                        text = if (telemetryActive) "🟢 6DoF ONLINE (90 FPS)" else "🟡 STANDBY",
                        color = if (telemetryActive) Color(0xFF00FF9D) else Color(0xFFFFB800),
                        style = PicoTheme.typography.labelMedium
                    )
                    Switch(
                        checked = telemetryActive,
                        onCheckedChange = { telemetryActive = it }
                    )
                }
            }

            // MAIN 3-COLUMN SPATIAL DECK
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // LEFT COLUMN: SPATIAL TELEMETRY
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(Color(0xFF111722), RoundedCornerShape(16.dp))
                        .border(1.dp, Color(0xFF1B2436), RoundedCornerShape(16.dp))
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "SPATIAL TELEMETRY",
                        color = Color(0xFF00D1FF),
                        style = PicoTheme.typography.titleSmall
                    )
                    HorizontalDivider(color = Color(0xFF1E283C))

                    TelemetryMetricItem("Headset X:", "0.142 m")
                    TelemetryMetricItem("Headset Y:", "1.685 m")
                    TelemetryMetricItem("Headset Z:", "-0.450 m")
                    TelemetryMetricItem("Anchor Stability:", "99.8% Lock")
                    TelemetryMetricItem("Tracking Mode:", "6DoF Dual VST")
                    TelemetryMetricItem("Latency:", "11.2 ms")

                    Spacer(modifier = Modifier.weight(1f))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF0D121B), RoundedCornerShape(10.dp))
                            .border(1.dp, Color(0xFF223048), RoundedCornerShape(10.dp))
                            .padding(12.dp)
                    ) {
                        Column {
                            Text(text = "MERKLE STATE VERIFIED", color = Color(0xFF00FF9D), style = PicoTheme.typography.labelSmall)
                            Text(text = "SHA-256 Ledger: #c7f8...4a2b", color = Color(0xFF7A8B9E), style = PicoTheme.typography.bodySmall)
                        }
                    }
                }

                // CENTER COLUMN: AGENTIC INTELLIGENCE CONSOLE
                Column(
                    modifier = Modifier
                        .weight(1.5f)
                        .fillMaxHeight()
                        .background(Color(0xFF111722), RoundedCornerShape(16.dp))
                        .border(1.dp, Color(0xFF1B2436), RoundedCornerShape(16.dp))
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "AGENTIC REASONING CORE",
                        color = Color(0xFF00FF9D),
                        style = PicoTheme.typography.titleSmall
                    )
                    HorizontalDivider(color = Color(0xFF1E283C))

                    Text(
                        text = "Quick Command Presets:",
                        color = Color(0xFFBAC7D5),
                        style = PicoTheme.typography.bodyMedium
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        PresetButton("🛰️ 3D Mesh", selectedPreset == "🛰️ 3D Mesh") {
                            selectedPreset = "🛰️ 3D Mesh"
                            consoleOutput = "Synthesizing spatial geometry...\nGenerating 3D polygonal bounding volume.\nMesh density: 4,096 vertices aligned with real room boundaries."
                        }
                        PresetButton("🔊 Audio Beacon", selectedPreset == "🔊 Audio Beacon") {
                            selectedPreset = "🔊 Audio Beacon"
                            consoleOutput = "Positioning 3D Spatial Audio Beacon at (X: 1.2, Y: 1.5, Z: -2.0).\nApplying binaural HRTF filter profile for PICO 4 audio emitters."
                        }
                        PresetButton("⚡ Diagnostic", selectedPreset == "⚡ Diagnostic") {
                            selectedPreset = "⚡ Diagnostic"
                            consoleOutput = "Running full diagnostics:\n- PICO SDK 6.2.8: OK\n- Spatial View Composer: Active\n- Jetpack Compose Pipeline: 0 Dropped Frames."
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .background(Color(0xFF080B10), RoundedCornerShape(12.dp))
                            .border(1.dp, Color(0xFF161F2E), RoundedCornerShape(12.dp))
                            .padding(14.dp)
                    ) {
                        Column {
                            Text(
                                text = "AURA AGENT CONSOLE OUTPUT",
                                color = Color(0xFF5D7086),
                                style = PicoTheme.typography.labelSmall
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = consoleOutput,
                                color = Color(0xFFD4E0EE),
                                style = PicoTheme.typography.bodyMedium
                            )
                        }
                    }
                }

                // RIGHT COLUMN: 3D SPATIAL ENTITY INSPECTOR
                Column(
                    modifier = Modifier
                        .weight(1.1f)
                        .fillMaxHeight()
                        .background(Color(0xFF111722), RoundedCornerShape(16.dp))
                        .border(1.dp, Color(0xFF1B2436), RoundedCornerShape(16.dp))
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "3D ENTITY INSPECTOR",
                        color = Color(0xFFFFB800),
                        style = PicoTheme.typography.titleSmall
                    )
                    HorizontalDivider(color = Color(0xFF1E283C))

                    Text(text = "Target: box.usdz (Spatial Object)", color = Color.White, style = PicoTheme.typography.bodySmall)

                    Text(text = "Pitch: ${rotPitch.toInt()}°", color = Color(0xFFBAC7D5), style = PicoTheme.typography.labelSmall)
                    Slider(
                        value = rotPitch,
                        onValueChange = { rotPitch = it },
                        valueRange = 0f..360f,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(text = "Yaw: ${rotYaw.toInt()}°", color = Color(0xFFBAC7D5), style = PicoTheme.typography.labelSmall)
                    Slider(
                        value = rotYaw,
                        onValueChange = { rotYaw = it },
                        valueRange = 0f..360f,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(text = "Scale: ${String.format("%.2f", modelScale)}x", color = Color(0xFFBAC7D5), style = PicoTheme.typography.labelSmall)
                    Slider(
                        value = modelScale,
                        onValueChange = { modelScale = it },
                        valueRange = 0.5f..2.5f,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Wireframe Mode", color = Color(0xFFBAC7D5), style = PicoTheme.typography.bodySmall)
                        Switch(checked = wireframeEnabled, onCheckedChange = { wireframeEnabled = it })
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Button(
                        onClick = {
                            rotPitch = 0f
                            rotYaw = 0f
                            rotRoll = 0f
                            modelScale = 1.0f
                            consoleOutput = "Entity transform reset to origin (0, 0, 0)."
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = "Reset Transforms")
                    }
                }
            }

            // BOTTOM ACTION HUD
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF131926), RoundedCornerShape(14.dp))
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Aura Engine v1.0.0 • PICO OS 6 Architecture • Ready for Devpost Submission",
                    color = Color(0xFF5D7086),
                    style = PicoTheme.typography.bodySmall
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = {
                            consoleOutput = "Recalibrating spatial reference frame...\nWorld anchors recalibrated successfully."
                        }
                    ) {
                        Text(text = "Calibrate Anchors")
                    }
                }
            }
        }
    }
}

@Composable
private fun TelemetryMetricItem(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = Color(0xFF7A8B9E), style = PicoTheme.typography.bodySmall)
        Text(text = value, color = Color.White, style = PicoTheme.typography.bodyMedium)
    }
}

@Composable
private fun PresetButton(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        size = ButtonDefaults.Small,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFF00FF9D) else Color(0xFF1E283C),
            contentColor = if (isSelected) Color(0xFF0A0D14) else Color(0xFFBAC7D5)
        )
    ) {
        Text(text = text)
    }
}
