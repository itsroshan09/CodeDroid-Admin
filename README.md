# CodeDroid Admin

A Java Android companion for inspecting CodeDroid account activity and feedback stored in Firebase Realtime Database.

**Java · Android SDK 34 · Gradle 8.4 · Firebase Realtime Database**

## Why I built this

I wanted to see what happens after a learner submits feedback in CodeDroid. A separate client lets the reviewer inspect incoming messages and user records without mixing those controls into the learning screens.

## How it works

| Source | Responsibility |
| --- | --- |
| [login.java](app/src/main/java/com/dailylife/codedroidadmin/login.java) | Reads entries from the `login` path in a fragment. |
| [message.java](app/src/main/java/com/dailylife/codedroidadmin/message.java) | Reads `feedback` records and extracts the name, mobile number and message. |
| [allusers.java](app/src/main/java/com/dailylife/codedroidadmin/allusers.java) | Provides the user list screen. |

## Design decisions and trade-offs

Both apps use the same Realtime Database paths. The admin client reads individual fields from snapshots. That makes the names of the fields a contract between two independently built apps. A renamed field can leave a blank row even when the database connection is healthy.

The user list also contains a removal action that calls `removeValue()` on a child. Restrict the demo to synthetic records. Hiding an admin screen in the learner app would not enforce authorization at the database.

## Example database record

At `feedback/demo-001`, add the following disposable record.

```json
{
  "name": "Demo learner",
  "mobileNumber": "0000000000",
  "message": "Please add a lifecycle diagram."
}
```

The user directory reads `users`, while the login fragment reads `login`. Seeding only `feedback` will leave those screens empty.

## Local setup

### 1. Get the source

```sh
git clone https://github.com/itsroshan09/CodeDroid-Admin.git
cd CodeDroid-Admin
```

### 2. Configure Android Studio

Open the cloned folder containing `settings.gradle.kts`. Install Android SDK Platform 34 in SDK Manager, select JDK 17 as the Gradle JDK and use the included Gradle 8.4 wrapper. Use a device or emulator running Android 7.0 (API 24) or later.

### 3. Connect a development database

Register `com.dailylife.codedroidadmin` in an isolated Firebase project, configure Realtime Database with restricted rules and replace `app/google-services.json` locally. Use synthetic records and keep the replacement configuration out of commits. Create the database before downloading the configuration so it points at the intended instance. If access is denied, check which identity the client presents and test against a restricted development instance. Keep production rules closed.

Register both application IDs separately if testing the learner app alongside this client. Point both at the same development instance. Start with a read-only review of the feedback list.

### 4. Build and launch

Sync the project and select the `app` run configuration. To check compilation independently from a connected device, run the following from the root.

```powershell
.\gradlew.bat :app:assembleDebug
```

On macOS or Linux use `sh gradlew :app:assembleDebug`. Look in `app/build/outputs/apk/debug/` for the debug artifact. Launch the app from Android Studio to exercise the screens.

## Walkthrough

Connect this app and the student client to the same development database. Create a synthetic feedback record with `name`, `mobileNumber` and `message` fields and inspect it in the feedback screen.

## What to verify

These are manual checks for a local build.

| Scenario | What to inspect |
| --- | --- |
| Open the feedback list | Compare each visible value with the sample object. |
| Change just the message in the test database | Check the rendered value after reopening the screen. |
| Inspect a missing field | Use a second synthetic row with a missing name to check how the UI handles incomplete data. |

## What I would improve next

Use authenticated staff roles and enforce the distinction between reading feedback and managing users in database rules. Add confirmation, audit history and a reversible deactivation operation for account management.

## Access model

Use separate test roles and enforce staff permissions in database rules. The dashboard displays account information, so use invented contact details in screenshots.
