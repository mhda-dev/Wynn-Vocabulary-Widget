# Introducing Wynn

> A daily vocabulary word on your home screen .

Wynn is a minimal Android home-screen widget that delivers one sophisticated English word every day. No app to open. No feed to scroll. Just a quiet card on your home screen that teaches you something new each morning.

---

## ✨ Features

- **One word per day** —  generates a B2+ level vocabulary word with part of speech and definition.
- **No app opening required** — WorkManager refreshes the widget automatically, even when the app is closed.
- **Never repeats** — recently used words are fed back into the prompt so the model avoids them.
- **Zero wasted API calls** — an idempotency check ensures Gemini API runs at most once per calendar day.
- **Designed to feel premium** 

---

## 📥 Install

Download the latest `wynn-release.apk` from the [Releases](../../releases) page.
🛠️ Tech Stack
Layer	Technology
Language	Kotlin
App UI	Jetpack Compose + Material 3
Widget UI	Jetpack Glance
AI	Google Gemini 
Persistence	SharedPreferences
Background work	WorkManager
Async	Kotlin Coroutines
Min SDK	API 26 (Android 8.0)

    Wynn is not on the Play Store. It ships as a signed APK via GitHub Releases
