# Health Advisor Mobile - Architecture Plan

## Overview
A modern Android application prototype built with Jetpack Compose and MVVM architecture.

## Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Networking**: Retrofit + OkHttp
- **Dependency Injection**: Hilt
- **Local Database**: Room (for caching advice)

## Installation on Physical Mobile Device

### Prerequisites
1.  **ADB Installed**: Ensure you have Android Debug Bridge on your PC.
2.  **Developer Options**: Enabled on your phone (Tap 'Build Number' 7 times).
3.  **USB Debugging**: Enabled in Developer Options.

### Steps
1.  **Build the APK**:
    In Android Studio: `Build > Build Bundle(s) / APK(s) > Build APK(s)`.
2.  **Connect Phone**: Connect via USB (approve 'Allow USB Debugging' on phone).
3.  **Install via CLI**:
    ```bash
    adb install path/to/your/app-debug.apk
    ```
4.  **Verify**: The "Health Advisor" icon will appear on your phone's home screen.

---

## Key Components

### 1. Data Layer
- **Retrofit API Interface**: Defines endpoints like `/api/auth/login` and `/api/ai/chat`.
- **Repository**: Orchestrates data flow between network and Room cache.

### 2. ViewModel Layer
- Handles UI state (Loading, Success, Error).
- Manages JWT token lifecycle using EncryptedSharedPreferences.

### 3. UI Layer (Jetpack Compose)
- **LoginScreen**: Input fields for credentials.
- **ChatScreen**: LazyColumn for messages, custom chat bubble components.
- **Theme**: Dark/Light mode support following Material 3 guidelines.

## Development Workflow
1. Initialize Kotlin project with Compose activity.
2. Implement Retrofit clients for the backend API.
3. Build the chat interface with interactive text input.
4. Integrate local caching for offline viewing.
