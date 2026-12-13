#!/bin/sh
set -eu
cd "$(dirname "$0")"
mkdir -p out
javac -d out src/hydrotrack/HydroTrackApp.java
cp assets/sr-hydrotrack-logo.png out/sr-hydrotrack-logo.png
java -cp out hydrotrack.HydroTrackApp
