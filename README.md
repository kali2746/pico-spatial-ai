# 🌌 Aura Spatial AI — Autonomous Spatial Computing Cockpit
> **Official Submission for the Build with AI Competition – PICO Space Program**
> **Track:** Android Track (Kotlin + PICO Spatial SDK v6.2.8 + Jetpack Compose)  
> **Developer:** API Bank AI / IC Neural Systems  
> **Target OS:** PICO OS 6 (PICO 4 Ultra / PICO Emulator)  
> **Devpost Project:** [Aura Spatial AI on Devpost](https://devpost.com/software/aura-spatial-ai-pico-os-6-spatial-cockpit)  
> **Demo Video:** [Watch Official 1080p Demo on YouTube](https://youtu.be/E3RIRuNfyR8)  
> **Release APK:** [Download app-release.apk v1.0.0](https://github.com/kali2746/pico-spatial-ai/releases/tag/v1.0.0)  

---

## 🎯 Executive Overview
**Aura Spatial AI** is a next-generation autonomous spatial computing cockpit engineered for PICO OS 6. Built entirely using agentic workflows (Antigravity & PICO CLI) and the official PICO Spatial SDK, Aura brings sovereign AI intelligence, 6DoF telemetry monitoring, and interactive 3D spatial entity manipulation directly into the user's immersive field of view.

---

## 🏆 Competition Award Categories
- **Android Track:** Fully native Android application leveraging the PICO Spatial SDK, Compose Spatial UI, and PICO OS 6 Spatial Shell.
- **Best Use of Frontier Models:** Real-time spatial agent intelligence analyzing user intentions, generating spatial telemetry interpretations, and directing 3D spatial scenes.
- **Best Use of Agentic Workflow:** Designed, architected, and built in real-time pairing with AI coding agents and the PICO CLI toolchain.

---

## 🏛️ System Architecture
```
+-----------------------------------------------------------------------------------+
|                            AURA SPATIAL COCKPIT UI                                |
|-----------------------------------------------------------------------------------|
|  [LEFT: SPATIAL TELEMETRY]   |   [CENTER: AGENTIC CORE]   |  [RIGHT: 3D INSPECTOR] |
|  - 6DoF Headset Pose (X,Y,Z) |   - Real-time Prompts      |  - 3D USDZ Transform   |
|  - Refresh Rate (90 FPS)     |   - Spatial Intelligence   |  - Pitch / Yaw / Roll  |
|  - Spatial Anchor Stability  |   - Quick Action Chips     |  - Scale & Coordinates |
|  - Merkle Memory Audit       |   - Output Console Log     |  - Wireframe / Texture |
+-----------------------------------------------------------------------------------+
|                        BOTTOM HUD: SYSTEM CONTROLS & SYNC                         |
+-----------------------------------------------------------------------------------+
```

---

## 🚀 Key Features
1. **Sovereign Spatial Telemetry:** Continuous display of spatial tracking vectors, headset pose orientation, and spatial anchor stability metrics.
2. **Interactive 3D Entity Manipulation:** Real-time manipulation of 3D spatial models (`box.usdz`) with direct angle, scale, and transform feedback.
3. **Agentic Command Center:** Integrated prompt presets for scene analysis, spatial beacon generation, and neural audio mapping.
4. **Zero-Headset Emulator Support:** Fully testable, buildable, and debuggable within the official PICO Emulator 6.2.1 on Windows.

---

## 🛠️ Tech Stack & Prerequisites
- **Language:** Kotlin 2.1.20 (JVM 11 Target)
- **Framework:** Jetpack Compose + PICO Spatial SDK v6.2.8 (`com.pico.spatial:bom:6.2.8`)
- **Build System:** Gradle 8.13.2 with Android Gradle Plugin 8.13.2
- **Compiler:** JDK 21 (Eclipse Adoptium OpenJDK 21.0.13)
- **PICO Toolchain:** `@picoxr/pico-cli` v0.7.0 & PICO Emulator v6.2.1

---

## 📦 How to Build and Run
```bash
# 1. Compile Debug APK
./gradlew assembleDebug

# 2. Launch the PICO Emulator
pico-cli emulator start

# 3. Install onto PICO Emulator via ADB
adb install -r app/build/outputs/apk/debug/app-debug.apk

# 4. Launch the Spatial App
adb shell am start -n com.icneuralsystems.spatialai/com.icneuralsystems.spatialai.platform.LaunchActivity
```

---

## 📜 License
Copyright © 2026 IC Neural Systems LLC. All rights reserved.
Developed for the PICO Space Program Hackathon.
