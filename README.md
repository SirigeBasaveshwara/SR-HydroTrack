# SR HydroTrack

SR HydroTrack is a hydration tracking micro project with Java desktop and SwiftUI iOS demonstrations. It records water intake, displays progress toward a daily goal, and keeps a chronological log of entries.

## Features

- Daily intake goal with progress indicator
- Quick-add serving sizes of 150 ml, 250 ml, and 500 ml
- Daily water entry log
- Undo for the most recent entry
- SR HydroTrack visual identity and supplied logo

## Java desktop application

The Java Swing application runs on macOS, Windows, and Linux with a JDK installed. From the repository root, run:

```sh
./run.sh
```

To compile and launch manually:

```sh
javac -d out src/hydrotrack/HydroTrackApp.java
cp assets/sr-hydrotrack-logo.png out/sr-hydrotrack-logo.png
java -cp out hydrotrack.HydroTrackApp
```

The desktop demo uses only the Java standard library. Intake entries are held in memory and reset when the application closes.

## iOS demonstration

The SwiftUI prototype is located in [`iOS-demo`](iOS-demo). Open `iOS-demo/SR HydroTrack.xcodeproj` and select an iPhone simulator to build and run it. Device installation requires Xcode signing with an Apple Account.

## Project structure

- `src/hydrotrack/HydroTrackApp.java` — Java Swing application
- `assets/sr-hydrotrack-logo.png` — SR HydroTrack logo
- `iOS-demo/` — SwiftUI iOS prototype
- `docs/PROJECT_REPORT.md` — micro project report

## Scope

This project is an educational prototype. The 2,000 ml goal is a sample value and is not an individualized medical recommendation. The current demonstrations do not synchronize data between devices.
