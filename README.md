# Mane-Kelsa Android App

Kotlin + Jetpack Compose Android Studio project for a hyper-local domestic work directory.

## What Is Built

- Kannada-first Compose UI
- Home screen similar to the reference image
- Service list screen
- Post task screen
- Worker profile screen
- Booking confirmation screen
- Chat mock screen
- My bookings screen
- Availability toggle
- Worker list sorted by availability and nearest street rank
- One-tap calling with `Intent.ACTION_DIAL`
- Firebase-ready availability repository

## Open In Android Studio

1. Open Android Studio.
2. Choose **Open**.
3. Select this project folder.
4. Let Gradle sync.
5. Run the `app` configuration on an emulator or Android phone.

## Firebase Setup

1. Create a Firebase project.
2. Add an Android app with package name:

```text
com.example.manekelsa
```

3. Download `google-services.json`.
4. Put it inside:

```text
app/google-services.json
```

5. In `app/build.gradle.kts`, uncomment:

```kotlin
id("com.google.gms.google-services")
```

6. In `MainActivity.kt`, connect the switch to `AvailabilityRepository.updateAvailability(...)`.

Firestore collection idea:

```text
workers/{phoneNumber}
  name: "ಲಕ್ಷ್ಮಿ ಬಾಯಿ"
  skill: "ಮನೆ ಸ್ವಚ್ಛತೆ"
  area: "ರಾಜಾಜಿನಗರ 2ನೇ ಕ್ರಾಸ್"
  streetRank: 1
  available: true
  rating: 4.6
```

## Next Improvements

- Replace avatar letters with real worker photos.
- Add login for resident and worker roles.
- Store posted tasks in Firestore.
- Add real chat using Firestore messages.
- Add Kannada strings in `res/values-kn/strings.xml` for production localization.
