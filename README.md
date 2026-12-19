# Kullan Vibe Android v2

A native Android tap recorder and looper using `AccessibilityService.dispatchGesture()`.

## What's new in v2

- Duplicate-recording guard: ignores a repeated `ACTION_UP` for the same touch down-time and suppresses near-identical taps at the same position within 85ms.
- Cooldown setting in the floating panel, adjustable from 0ms to 2000ms in 25ms steps. Default is 80ms and is saved between service restarts.
- Minimize/restore control in the panel header (`−` / `+`).
- Speed setting persists between service restarts.
- PLAY button toggles to STOP playback; the separate STOP button stops recording/playback.
- Version code bumped to 2 so Android can install this build as an update over v1.
- Java and Kotlin compilation targets both set to JVM 17.

## Build

Open this folder in Android Studio (JDK 17, Android Gradle Plugin 8.7.3), or build with Gradle 8.9:

```bash
gradle assembleDebug
```

APK output:

`app/build/outputs/apk/debug/app-debug.apk`

## Install/update

Install the resulting APK over v1. Since `applicationId` is unchanged and `versionCode` is higher, Android should treat it as an update. Your saved macro/preferences are normally retained when updating the existing app; uninstalling first would erase app data.

If updating over the current app does not refresh the accessibility service, turn the service off and back on in Android Accessibility settings, or restart the phone once.

## Notes

- This version has not been physically tested on a Galaxy S21 Ultra in this environment. Test with a few non-critical taps first.
- The duplicate guard can discard intentional same-location taps made less than 85ms apart. Increase/decrease `DUPLICATE_DEBOUNCE_MS` in `MacroAccessibilityService.kt` if your use case needs a different trade-off.
- Android's accessibility gesture dispatcher may add latency; cooldown is a minimum delay between completed replayed gestures, not a guarantee of exact millisecond timing.
- The recording overlay forwards one-finger touch sequences to the app underneath. Two-finger gestures are not supported during recording.
- The service does not inspect screen contents or transmit data over the network.
