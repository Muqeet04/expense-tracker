# Expense Tracker

Android-first personal expense tracker (PKR default). This repository contains the application source, synthetic fixtures, and setup instructions. No real financial data is included.

## Build status

Requires Android Studio with Android SDK 35 and JDK 17. Run `./gradlew testDebugUnitTest assembleDebug`. The app has no `INTERNET` permission and does not use analytics or cloud backup.

## Privacy and setup

Transactions and parsing stay on device. Capture starts paused. The user must separately opt in and select notification access. SMS direct capture is optional and uses only `RECEIVE_SMS`; there is no `READ_SMS` or default-SMS role. Configure allowed sender names in Settings. If SMS permission is unavailable, use the SMS notification source or paste an alert manually. Notification content is parsed transiently and not stored unless it matches an allowed, supported transaction pattern; ambiguous matches go to review.

See [SETUP.md](SETUP.md) for install and phone setup.
