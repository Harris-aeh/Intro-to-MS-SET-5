# Set 5 — Simple Maze Game (Android, Java)

| Field | Value |
|---|---|
| **Course** | Introduction to Mobile Systems |
| **Lab** | 5 |
| **Student Name** | Harris Jima |
| **Student ID** | 54824 |

## Description

This app implements a maze navigation game where the player moves between rooms in a 4×4 grid.
Each room is encoded as an integer bitmask (1=left, 2=right, 4=up, 8=down, 16=start marker); direction buttons turn green when a door is available and grey when blocked.
The game begins at room `[1][0]` (value 28 = start marker + up + down) and ends when the player reaches room `[1][2]` (value 0), which triggers the result screen with Play Again and Back to Menu options.

## How to build

Open in Android Studio & sync Gradle, and then run on an emulator or any other android device through the APK.
