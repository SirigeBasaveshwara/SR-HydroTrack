# Micro Project Report: SR HydroTrack

## 1. Project overview
SR HydroTrack is a compact Java application demo for recording daily water intake. The dashboard shows the current total against a 2,000 ml goal, offers quick-add buttons, and lists logged amounts.

## 2. Problem statement
People may forget how much water they have had during a busy day. A simple tracker can make intake visible and provide a gentle prompt to keep logging. SR HydroTrack demonstrates that basic workflow without requiring a user account or network connection.

## 3. Objectives
- Create a small hydration tracking interface using Java.
- Add common serving sizes with one click.
- Show daily intake and progress toward a configurable goal.
- Display a reverse-chronological log and allow the last entry to be undone.

## 4. Tools and technologies
- Language: Java
- UI: Java Swing
- Java standard library: Swing, AWT, collections, and `java.time`
- Development environment: JDK and a Java editor or terminal
- Target for this demo: desktop Java runtime (Mac/Windows/Linux)

## 5. Platform and sharing note
The provided implementation is a Java Swing desktop demo, not an iOS app. iPhones do not run desktop Java Swing programs. The student can run the demo on a Mac and share the source and this report with a friend who uses an iPhone. The friend can read the report on iPhone, but to install a working phone app, the project would need a separate iOS implementation (commonly Swift/SwiftUI) or a compatible cross-platform mobile framework and appropriate signing/distribution.

## 6. Design and implementation
The screen uses the supplied SR logo, a blue and navy palette with three sections: app title/date, a goal card, and the day's log. Three quick-add buttons append 150 ml, 250 ml, or 500 ml to an in-memory list. The total is recalculated from the list after each change. The progress bar stops visually at the configured 2,000 ml goal, while the displayed total can exceed it. Undo removes the most recently added item. All screen changes run through Swing's event dispatch thread.

## 7. User workflow
1. Launch SR HydroTrack on a computer with Java installed.
2. Read the daily total and progress bar.
3. Tap a serving-size button after drinking water.
4. Review the newest entry at the top of the log.
5. Use **Undo last entry** to remove an accidental addition.
6. Close the app; entries reset because this demo does not persist data.

## 8. How to run
From the `HydroTrack` directory, run `./run.sh`, or compile and launch manually:

```sh
javac -d out src/hydrotrack/HydroTrackApp.java
java -cp out hydrotrack.HydroTrackApp
```

## 9. Scope and limitations
The supplied SR logo is stored at `assets/sr-hydrotrack-logo.png` and is used as the application window icon. This is an educational demonstration, not medical advice or a clinically validated hydration recommendation. The 2,000 ml value is a sample goal and can differ from an individual's needs. The demo has no reminders, user profiles, persistent storage, or phone-specific deployment.

## 10. Future improvements
- Let users set their own goal and serving sizes.
- Save entries by date so data remains after restart.
- Add optional reminders and a weekly summary.
- Build a phone version with an appropriate mobile framework and test it on the intended device.

## 11. Conclusion
SR HydroTrack demonstrates a clear daily logging flow in Java: add intake, review the log, undo an entry, and see progress. It is ready to run as a small Mac desktop demo and to share with an iPhone user as source and report, with the platform limitation stated clearly.
