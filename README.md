# Expense Tracker

A privacy-first Android expense tracker for personal use. PKR is the default currency. Transaction records and alert parsing stay on the device.

**[Download the APK](https://github.com/Muqeet04/expense-tracker/releases/latest/download/app-debug.apk)** · [SHA-256 checksum](https://github.com/Muqeet04/expense-tracker/releases/latest/download/app-debug.apk.sha256) · [All releases](https://github.com/Muqeet04/expense-tracker/releases)

## Current features

- Record income and expenses manually in PKR.
- View income, expenses, and net totals, browse transaction history, and search by category, source, or note.
- Edit or delete a transaction; add a category and note.
- Set a monthly expense budget and see current-month progress.
- Optionally capture transaction-shaped notifications from apps you select, or direct SMS from exact sender IDs you allowlist.
- Review ambiguous transaction-shaped alerts, pause capture, revoke Android access, and delete local records.
- Deduplicate using explicit transaction references, with a hash of the normalized alert text as a fallback. Amount alone is never used as a duplicate key.

This is an early personal MVP. See [ROADMAP.md](ROADMAP.md) for features still to build.

## Build and test

Use JDK 17 and Android SDK Platform 35. The Gradle 8.9 wrapper is included:

```sh
./gradlew testDebugUnitTest assembleDebug
```

The debug APK is created at `app/build/outputs/apk/debug/app-debug.apk`. To install on a connected Android device, use Android Studio or:

```sh
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Debug signing is for personal testing. A production release needs a separately managed signing key; signing material does not belong in this repository.

## Privacy

The app declares no `INTERNET` permission, analytics, cloud sync, or Android backup. Manual use requires no special access. Capture starts paused. Notification access is opt-in and limited to selected app packages. Direct SMS is separately opt-in and uses only `RECEIVE_SMS`; the app does not request `READ_SMS` or the default SMS role. If direct SMS is unavailable, use SMS-app notifications or paste an alert manually.

Synthetic bank and wallet examples live in `fixtures/`. Do not add real messages, financial data, local databases, or signing keys to source control. See [SETUP.md](SETUP.md) for first-run source setup and privacy controls.
