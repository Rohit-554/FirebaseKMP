# Firebase KMP

A Kotlin Multiplatform project with Firebase integration targeting Android and iOS platforms.

## Tech Stack

![Kotlin](https://img.shields.io/badge/Kotlin-2.3.0-7F52FF?style=flat&logo=kotlin&logoColor=white)
![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-1.9.3-4285F4?style=flat&logo=jetpackcompose&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-GitLive%202.4.0-FFCA28?style=flat&logo=firebase&logoColor=black)
![AGP](https://img.shields.io/badge/Android%20Gradle%20Plugin-8.11.2-3DDC84?style=flat&logo=android&logoColor=white)

### Dependencies

**Core**
- Kotlin: `2.3.0`
- Compose Multiplatform: `1.9.3`
- Android Gradle Plugin: `8.11.2`

**UI & Components**
- Compose Material 3: `1.3.1`
- Material Icons Extended: `1.9.3`
- AndroidX Activity Compose: `1.12.2`
- AndroidX Lifecycle: `2.9.6`

**Firebase (GitLive SDK)**
- Firebase Storage: `2.4.0`
- Firebase Firestore: `26.0.2`
- Google Services Plugin: `4.4.4`

**Networking & Media**
- Ktor (via Coil): `3.0.1`
- Coil 3: `3.0.1`
- Compose Multiplatform Media Player: `1.0.51`

**Target Platforms**
- Android: Min SDK 24, Target SDK 36, Compile SDK 36
- iOS: ARM64 & Simulator ARM64

## Prerequisites

- JDK 11 or higher
- Android Studio or IntelliJ IDEA with Kotlin Multiplatform plugin
- Xcode (for iOS development)
- Firebase project setup

## Firebase Setup

This project requires Firebase configuration files for both Android and iOS platforms.

### Android Setup

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project or select an existing one
3. Add an Android app to your Firebase project
4. Register your app with package name: `io.jadu`
5. Download the `google-services.json` file
6. Place the file in: `/composeApp/google-services.json`

### iOS Setup

1. In the same Firebase project, add an iOS app
2. Register your app with the bundle identifier from your Xcode project
3. Download the `GoogleService-Info.plist` file
4. Place the file in: `/iosApp/iosApp/GoogleService-Info.plist`

### Important Notes

- Both configuration files are required for the project to build successfully
- Do not commit these files to version control (they are already in `.gitignore`)
- Ensure your Firebase project has Storage and Firestore enabled

## Project Structure

```
/composeApp
├── src/
│   ├── commonMain/        # Shared code for all platforms
│   ├── androidMain/       # Android-specific code
│   └── iosMain/          # iOS-specific code
└── google-services.json  # Android Firebase config (add this)

/iosApp
├── iosApp/
│   └── GoogleService-Info.plist  # iOS Firebase config (add this)
└── iosApp.xcodeproj/
```

## Building the Project

### Android

Build and run from terminal:

**macOS/Linux:**
```shell
./gradlew :composeApp:assembleDebug
```

**Windows:**
```shell
.\gradlew.bat :composeApp:assembleDebug
```

Or use the run configuration in Android Studio.

### iOS

1. Open the `/iosApp` directory in Xcode
2. Select your target device or simulator
3. Click Run or press `Cmd + R`

Alternatively, use the iOS run configuration in your IDE.

## Features

- Cross-platform Firebase Storage integration
- Firebase Firestore database support
- Image loading with Coil 3
- Video playback with Compose Multiplatform Media Player
- Modern Material 3 UI components
- Shared business logic across Android and iOS

## License

This project is available for personal and commercial use.

## Resources

- [Kotlin Multiplatform Documentation](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)
- [Compose Multiplatform](https://www.jetbrains.com/lp/compose-multiplatform/)
- [GitLive Firebase SDK](https://github.com/GitLiveApp/firebase-kotlin-sdk)
- [Firebase Console](https://console.firebase.google.com/)

