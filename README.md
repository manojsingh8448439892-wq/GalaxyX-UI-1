# GalaxyX UI (starter project)

A lightweight, ColorOS-inspired Android launcher starter for Infinix X668 / Android 12.
This is an **app project**, not a custom ROM and not Android 15. It does not replace XOS,
modify system partitions, unlock the bootloader, or change the system control centre.

## Build an APK
1. Open this folder in a compatible Android IDE that supports Android Gradle Plugin 8.7.3.
2. Use JDK 17.
3. Let Gradle sync and download the Android Gradle Plugin and SDK platform 35.
4. Run the `assembleDebug` Gradle task.
5. The APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

If your phone IDE cannot support AGP 8.7.3 or SDK 35, it may not compile this project.
Do not download random prebuilt APKs claiming to be this project.

## Install and set as home
Install the generated debug APK, then open Android Settings > Apps > Default apps > Home app
and select GalaxyX UI. Menu wording varies by XOS version.

## Notes
- The app uses only standard Android APIs.
- It lists launchable apps and opens them when tapped.
- The design is an original, simple ColorOS-inspired layout, not OPPO's proprietary software.
- This starter has not been compiled or tested on physical X668 hardware.
