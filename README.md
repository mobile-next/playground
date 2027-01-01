# 🛝 Playground

<img src="ios/playground/Assets.xcassets/AppIcon.appiconset/AppIcon.png" alt="Playground app icon" width="128" height="128" align="right">

Playground for iOS and Android is an app that exercises a wide range of native UI components, web view integration, and accessibility attributes.

## 🗂️ Structure

```
playground/
├── ios/        # SwiftUI app (Xcode project)
├── android/    # Kotlin app (Gradle project)
└── shared/     # Kotlin Multiplatform module with the Ktor requests of both apps
```

Both implementations are feature-equivalent: same screens, same components, same accessibility labels.

## 📱 Screens

### 🏠 Home
Navigation links to the two demo screens.

### 🧩 Basic UI
A scrollable showcase of native components:

| Category | Components |
|---|---|
| ✏️ Text input | Text field, password field, multiline editor |
| 🎛️ Controls | Toggle switch, stepper (0–100), reset button |
| 🎚️ Slider | 0.0–1.0 range with live value display |
| 📋 Pickers | Dropdown picker + segmented control (3 options each) |
| 📅 Date picker | Native date selector with formatted display |
| ⏳ Progress | Horizontal progress bar + activity indicator |
| 🏷️ Labels | Icon label, plain label, tappable hyperlink |
| 💬 Dialogs | Alert dialog, confirmation dialog, contextual menu |
| 📤 Share / Photos | Share sheet + photo picker |

Every element carries an accessibility identifier (iOS) or content description (Android).

### 🌐 Web View
Loads a URL inside a native `WKWebView` (iOS) / `WebView` (Android) with JavaScript and DOM storage enabled.

### 🔐 SharedPref / Keychain
Save, load, and delete a username and password using platform-native storage:

| Platform | Username | Password |
|---|---|---|
| iOS | Keychain (`kSecClassGenericPassword`) | Keychain (`kSecClassGenericPassword`) |
| Android | `SharedPreferences` | `EncryptedSharedPreferences` (AES256-GCM) |

Includes a reveal/hide toggle for the password field.

## 🔨 Building

### 🍎 iOS

Requirements: Xcode 15+, iOS 17+ simulator or device.

The Ktor requests are in Kotlin, which needs JDK 17+ and the Android SDK. Build them first, and again
after changing `shared/`:

```
make -C ios shared
open ios/playground.xcodeproj
```

Select a simulator or device and press Run (⌘R).

### 🤖 Android

Requirements: Android Studio Hedgehog+, min SDK 26, compile SDK 37.

```
cd android
./gradlew assembleOkhttp5Debug
```

There are two flavors, because an app can only have one version of OkHttp: `okhttp5`, with Ktor, and
`okhttp4`, without. They have the same package name, so installing one replaces the other.

Or open the `android/` folder in Android Studio and run the `app` configuration.

## 📄 License

Apache 2.0 — see [LICENSE](LICENSE).
