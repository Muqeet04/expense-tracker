# Setup and install

## Build a debug APK

Install JDK 17 and Android SDK Platform 35. The Gradle 8.9 wrapper is included. From the project root run:

```sh
./gradlew testDebugUnitTest assembleDebug
```

The debug APK is `app/build/outputs/apk/debug/app-debug.apk`. Install with Android Studio or `adb install -r app/build/outputs/apk/debug/app-debug.apk`. This debug build uses Android's debug signing key and is for personal testing; do not use it as a production release.

## First launch and sources

Manual entry works without special access. Choose notification app packages explicitly in Capture controls, then open Android's Notification Access screen and grant access to Expense Tracker. Finally turn on selected notification capture. Capture begins paused. The listener inspects only the chosen packages and stores a supported transaction or a transaction-shaped uncertain alert for review.

For direct SMS, first enter exact bank/wallet sender IDs in the allowlist, then enable SMS capture and grant `RECEIVE_SMS` if Android presents the prompt. The app does not ask for `READ_SMS` or the default SMS role. On devices where direct receive is restricted, leave it off and use selected SMS-app notifications or paste one alert. Duplicate detection first uses explicit transaction references, then hashes the normalized full alert text so matching SMS and app notices can collapse across sources. Amount alone is never a fingerprint; different alert text with the same amount remains a separate transaction.

Use Pause all capture to turn off both capture paths. Revoke notification access in Android settings and SMS permission in App info. Delete all records removes local records and review items. Demo alert text in `fixtures/` is synthetic and is never seeded into the app.

## Privacy

No network permission, analytics, cloud sync, or Android backup is configured. Records use app-private SharedPreferences on device. No account credentials are requested. Sensitive authentication messages are rejected before parsing. Install with a debug key for personal testing only; a production release needs a signing key kept outside this repository.
