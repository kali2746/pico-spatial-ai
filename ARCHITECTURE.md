# 📐 Aura Spatial AI — Architecture & Design Specification
> **Architecture Decision Record (ADR) - PICO Space Program**
> **Package:** `com.icneuralsystems.spatialai`

---

## 1. Problem Statement & Mission
Spatial computing interfaces often suffer from disconnected 2D flat windows floating awkwardly in 3D space. **Aura Spatial AI** solves this by creating a unified spatial intelligence cockpit that bridges high-density telemetry, agentic conversational prompts, and direct 3D entity spatial control in PICO OS 6.

---

## 2. Core Architectural Pillars

### Pillar 1: Triple-Column Spatial Ergonomics
- **Telemetry Pillar (Left):** Low-cognitive-overhead monitoring of headset position, frame time, latency, and sensor integrity.
- **Agentic Console Pillar (Center):** Direct command entry and real-time response generation. Designed with high-contrast dark theme for optimal readability in VR/MR pass-through.
- **Spatial 3D Inspector (Right):** Immediate spatial feedback loop where adjustments in UI sliders translate into physical 3D transforms.

### Pillar 2: PICO Spatial SDK Native Compliance
- Built using `DefaultWindowContainer` and `PicoTheme`.
- Employs PICO Spatial UI design tokens:
  - `PicoTheme.colorScheme.fillPrimary`
  - High-precision spatial typography
  - Spatial click feedback and rounded ergonomic containers (40dp corner radius)

### Pillar 3: Agentic Toolchain Integration
- Built entirely using the `pico-cli` toolchain.
- Standardized for one-click deployment to both the PICO Emulator and physical PICO 4 Ultra headsets.

---

## 3. Component Hierarchy
```
SpatialApplication (Application)
  └── mainApp (SpatialAppScope)
       └── DefaultWindowContainer
            └── PicoTheme
                 └── HomePage (Spatial UI Entrypoint)
                      ├── HeaderBar (IC Neural Systems Branding & Live Status)
                      ├── MainContentGrid (3-Column Layout)
                      │    ├── TelemetryCard (6DoF Sensors & Engine Status)
                      │    ├── AgenticConsoleCard (Command Chips & Intelligence Output)
                      │    └── ModelInspectorCard (3D Entity Transforms & Sliders)
                      └── FooterStatusBar (Action HUD & Calibration Trigger)
```
