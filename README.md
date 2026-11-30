# Prosper Launcher 4.1 Android project

This is the native Android source project for Prosper Launcher 4.1, intended for Android 13 and newer-compatible launcher behavior.

## Build without a PC
1. Upload the contents of this folder to a GitHub repository (not the ZIP file itself).
2. Open the repository's **Actions** tab.
3. Select **Build Prosper Launcher 4.1 APK** and tap **Run workflow** if it has not started automatically.
4. When the workflow finishes successfully, open the run and download the artifact named **Prosper-Launcher-4.1-APK**.
5. Extract the downloaded artifact ZIP. Install `app-debug.apk` on the Galaxy A51.
6. Press Home and choose **Prosper Launcher 4.1**, then select **Always** if you want it as the default launcher.

## Notes
- This is a native launcher foundation, not the AppDeploy web preview.
- The app list, app search, and opening installed apps are native Android features.
- Android controls the system status bar, notification shade, and system quick settings. A third-party launcher cannot fully replace those system surfaces without privileged access.
- The dock labels are visual shortcuts in this first native build; app-grid icons are the working app launchers.
- The APK produced by this workflow is a debug build for testing, not a Play Store release.
