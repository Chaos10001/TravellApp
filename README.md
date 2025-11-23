# TravelApp 🌍✈️

**TravelApp** is a modern Android application designed to help users discover and book travel destinations. Built with **Kotlin** and **Jetpack Compose**, it features a clean, intuitive UI for browsing locations and viewing travel details.

## 🚀 Features

*   **Destination Showcase:** Explore beautiful locations with high-quality imagery (e.g., "Coeurdes Alpes", "Aspen").
*   **Detailed Insights:** View ratings (e.g., 4.5 stars), read reviews, and browse rich descriptions of travel spots.
*   **Interactive Booking:** A bottom-aligned booking interface displaying real-time pricing and a "Book Now" action.
*   **Modern UI:** Fully declarative UI using **Jetpack Compose** and Material Design 3.

## 📸 App Preview

<!-- You can upload screenshots to your repo and link them here later -->
<p align="center">
  Details Screen
  <br>
  <img src="https://via.placeholder.com/300x600?text=Details+Screen" alt="Details Screen" width="250"/>
</p>

## 🛠️ Tech Stack

*   **Language:** [Kotlin](https://kotlinlang.org/)
*   **UI Toolkit:** [Jetpack Compose](https://developer.android.com/jetpack/compose)
*   **Design System:** [Material3](https://m3.material.io/)
*   **Navigation:** Jetpack Navigation Compose
*   **Architecture:** MVVM (Model-View-ViewModel)

## 📂 Project Structure

```text
com.example.travellapp
├── configs
│   └── Destination.kt          <-- Data models and configurations
├── naviagtion
│   ├── BottomNavigationBar.kt  <-- Bottom navigation UI
│   └── NavGraph.kt             <-- Navigation graph definition
├── screens
│   ├── dashboard
│   │   ├── bars                <-- Main dashboard screens (tabs)
│   │   │   ├── FavoritesScreen.kt
│   │   │   ├── HomeScreen.kt
│   │   │   ├── ProfileScreen.kt
│   │   │   └── SearchScreen.kt
│   │   ├── component
│   │   │   └── home            <-- Home screen components
│   │   │       ├── CategoryTabs.kt
│   │   │       ├── DestinationCard.kt
│   │   │       ├── Popular.kt
│   │   │       └── TravelDetails.kt
│   │   └── Dashboard.kt        <-- Main Dashboard container
│   └── splashscreen
│       └── SplashScreen.kt     <-- App Splash Screen
├── ui
│   └── theme                   <-- App Theme (Colors, Typography)
└── MainActivity.kt             <-- Entry point
```

## 🏃‍♂️ How to Run

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/Chaos10001/TravellApp.git
    ```
2.  **Open in Android Studio:**
    *   Launch Android Studio.
    *   Select **Open**.
    *   Navigate to the cloned `TravellApp` folder.
3.  **Build and Run:**
    *   Let Gradle sync finish.
    *   Select an Emulator (Pixel 6/7 recommended) or physical device.
    *   Click the green **Run** arrow.
