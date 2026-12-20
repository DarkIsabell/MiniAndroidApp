# Mini Android App

A simple Android application, there is some features like, local database persistence, robust networking, and login session management.

---

## 🚀 Features & Capabilities

- **Clean Architecture & MVVM**: Clear separation of concerns across Presentation, Domain, and Data layers.
- **Reactive Data Flow**: Powered by Kotlin Coroutines and Flows with Lifecycle LiveData integration.
- **Local Persistence**: Room Database for offline caching and favorites management.
- **Networking**: Retrofit with OkHttp Logging Interceptor communicating with JSONPlaceholder API.
- **Dependency Injection**: Koin for lightweight and modular DI.
- **Session Management & Auto-Logout**: Secure session handling with automated idle timeout detection (auto-logout after inactivity in both foreground and background).

---

## 🛠️ Tech Stack & Libraries

- **Language**: Kotlin
- **Architecture**: Clean Architecture + MVVM
- **Dependency Injection**: [Koin](https://insert-koin.io/)
- **Local Database**: [Android Room](https://developer.android.com/training/data-storage/room)
- **Networking**: [Retrofit](https://square.github.io/retrofit/) & [OkHttp](https://square.github.io/okhttp/)
- **Concurrency**: [Kotlin Coroutines & Flow](https://kotlinlang.org/docs/coroutines-guide.html)
- **UI & Layouts**: ViewBinding, Material Design 3, ConstraintLayout, [SDP/SSP](https://github.com/intuit/sdp) (Scalable DP/SP)
- **Testing**: JUnit, Mockito, Kotlin Coroutines Test

---

## 📥 How to Clone and Setup

### 1. Clone the Repository
Open your terminal and run the following command to clone the project:
```bash
git clone https://github.com/DarkIsabell/MiniAndroidApp.git
cd MiniAndroidApp
```

### 2. Configure `local.properties`
The app requires `BASE_URL` to be defined in your local properties for API communication.

Open or create `local.properties` in the root directory of the project and ensure it contains:
```properties
BASE_URL=https://jsonplaceholder.typicode.com/
```

### 3. Open in Android Studio
1. Open **Android Studio**.
2. Select **Open** and choose the root directory of the `MiniAndroidApp` project.
3. Allow Gradle to synchronize dependencies.

---

## ⚙️ How to Build and Run

- **Run via Android Studio**: Click the **Run** (`▶`) button with an emulator or physical device selected.
- **Run via Terminal (Gradle)**:
  - Assemble Debug APK:
    ```bash
    ./gradlew :app:assembleDebug
    ```
  - Run Unit Tests:
    ```bash
    ./gradlew :app:testDebugUnitTest
    ```
