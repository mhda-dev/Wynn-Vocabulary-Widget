# Introducing Wynn

> A daily vocabulary word on your home screen .

Wynn is a minimal Android home-screen widget that delivers one sophisticated English word every day. No app to open. No feed to scroll. Just a quiet card on your home screen that teaches you something new each morning.

---

## ✨ Features

- **One word per day** —  generates a B2+ level vocabulary word with part of speech and definition.
- **No app opening required** — WorkManager refreshes the widget automatically, even when the app is closed.
- **Never repeats** — recently used words are fed back into the prompt so the model avoids them.
- **Zero wasted API calls** — an idempotency check ensures Gemini runs at most once per calendar day.
- **Designed to feel premium** 

---

## 📥 Install

Download the latest `wynn-release.apk` from the [Releases](../../releases) page.

**Option A — ADB (fastest, no waits):**
```bash
adb install -r wynn-release.apk

Option B — Direct install on phone:

    Download the APK

    Tap it, allow "Install from unknown sources" for your browser/file manager

    If Android shows a developer-verification warning, follow the on-screen "advanced flow" — it imposes a one-time 24-hour delay

Option C — Obtainium (auto-updates):
Install Obtainium, add this repo's URL, and it will install and auto-update Wynn from Releases.


🛠️ Tech Stack
Layer	Technology
Language	Kotlin
App UI	Jetpack Compose + Material 3
Widget UI	Jetpack Glance
AI	Google Gemini (gemini-3.5-flash-lite)
Persistence	SharedPreferences
Background work	WorkManager
Async	Kotlin Coroutines
Min SDK	API 26 (Android 8.0)

    Wynn is not on the Play Store. It ships as a signed APK via GitHub Releases
