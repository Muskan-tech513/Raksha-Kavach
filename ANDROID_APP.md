# Raksha-Kavach Android App

This folder is now an Android Studio project for a native Kotlin app using Jetpack Compose.

## What is implemented

- Splash screen
- Worker / Supervisor role selection
- Phone number and local demo OTP flow
- Bilingual English/Hindi UI signal for worker safety flows
- Branded high-contrast industrial UI with safer touch targets
- Worker dashboard with safety score, quick actions and avatar preview
- Shift readiness, toolbox talk, buddy verification and emergency SOS entry
- Searchable task selector for Welding, Digging Trench, Height Work, Demolition, Masonry and Electrical
- Task-specific PPE checklist with live compliance and safety advice
- Risk meter with missing gear warnings
- 2D safety avatar that visually applies checked gear
- Daily safety quiz
- Incident / near-miss report flow with generated report confirmation
- Training modules and first-aid emergency guide
- Worker profile, badges, statistics and task history
- Supervisor dashboard, worker detail, reports, alerts and team analytics screens
- Android permissions declared for internet, camera, location and notifications

## Run

1. Open this directory in Android Studio.
2. Let Gradle sync the project.
3. Run the `app` configuration on an emulator or Android device.

The app is intentionally offline-first for the first working prototype. Firebase OTP, Room DB, backend sync, Lottie assets, FCM and PDF export can be connected next without changing the main user flow.
