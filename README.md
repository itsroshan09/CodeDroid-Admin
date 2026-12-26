# CodeDroid Admin

A Java Android companion for inspecting CodeDroid account activity and feedback stored in Firebase Realtime Database.

## How it works

| Source | Responsibility |
| --- | --- |
| [login.java](app/src/main/java/com/dailylife/codedroidadmin/login.java) | Reads entries from the `login` path in a fragment. |
| [message.java](app/src/main/java/com/dailylife/codedroidadmin/message.java) | Reads `feedback` records and extracts the name, mobile number and message. |
| [allusers.java](app/src/main/java/com/dailylife/codedroidadmin/allusers.java) | Provides the user list screen. |

## Local setup

Open the repository root in Android Studio with Android SDK 34 installed. Use a device or emulator running API 24 or later.

Register `com.dailylife.codedroidadmin` in an isolated Firebase project, configure Realtime Database with restricted rules and replace `app/google-services.json` locally. Use synthetic records and keep the replacement configuration out of commits.

Sync Gradle and run the `app` configuration. To build a debug APK from the root, use `./gradlew :app:assembleDebug` or `.\gradlew.bat :app:assembleDebug` on Windows.

## Walkthrough

Connect this app and the student client to the same development database. Create a synthetic feedback record with `name`, `mobileNumber` and `message` fields and inspect it in the feedback screen.

## Access model

Use separate test roles and enforce staff permissions in database rules. The dashboard displays account information, so use invented contact details in screenshots.
