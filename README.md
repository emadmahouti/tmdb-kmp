# 🎬 Kotlin Multiplatform TMDB App

A **Kotlin Multiplatform (KMP)** and **Compose Multiplatform (CMP)** application that integrates with the [TMDB (The Movie Database) API](https://www.themoviedb.org/documentation/api) to showcase modern multiplatform development with a shared codebase for Android and iOS.

This project demonstrates how to structure a scalable KMP app with Compose UI, network layer, and clean architecture.

---

## 🚀 Features

### ✅ Implemented
- **Home Page**
  - Displays trending and popular movies fetched from TMDB API.
  - Lazy grid movie list with smooth scrolling.
  - Responsive Compose Multiplatform UI.

- **Movie Detail (PDP) Page**
  - Displays movie details, poster, rating, overview, and release date.
  - Reactive state management using Kotlin coroutines and Flow.

### 🧩 Coming Soon
- Search Page
- Watchlist / Favorites
- Improved UI transitions and animations

---

## 🏗️ Tech Stack

| Layer | Technologies Used |
|-------|--------------------|
| **Language** | [Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html) |
| **UI** | [Compose Multiplatform](https://github.com/JetBrains/compose-multiplatform) |
| **Networking** | [Ktor Client](https://ktor.io/docs/getting-started-ktor-client.html) |
| **Dependency Injection** | [Koin](https://insert-koin.io/) |
| **Serialization** | [Kotlinx Serialization](https://github.com/Kotlin/kotlinx.serialization) |
| **Coroutines** | For async & reactive state updates |
| **Navigation** | Compose navigation |

---

## 🧠 Architecture

The project follows **Clean Architecture** principles with **shared business logic**:
