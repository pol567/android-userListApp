# Android User List App

A modern Android application built with **Kotlin** and **Jetpack Compose** that fetches users from the RandomUser API and displays them in a paginated list with swipe-to-refresh support.

---

## 🚀 Architecture
- Single Activity
- MVVM (Model-View-ViewModel)
- Repository Pattern
- Sealed UI State

---

## 🧠 Tech Stack
- Kotlin
- Jetpack Compose
- Ktor (Networking)
- Kotlinx Serialization
- Compose Navigation
- Coroutines

---

## ✨ Features
✅ Fetch users from RandomUser API
✅ Infinite scrolling (pagination)
✅ Swipe-to-refresh
✅ Loading & error states
✅ Detail screen with argument passing
✅ Clean architecture

---

## 📌 Key Design Decisions
- DTO mapped to domain models to decouple API contracts.
- Shared ViewModel prevents unnecessary network calls.
- Seeded pagination ensures consistent dataset ordering.
- Immutable UI state guarantees predictable UI rendering.

---

## 🔮 Future Improvements
- Paging 3
- Offline caching
- Dependency Injection (Hilt/Koin)
- UI polishing & animations

---

