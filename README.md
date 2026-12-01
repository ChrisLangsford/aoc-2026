# Advent of Code 2026

Java 27, Spring Boot 4.2.0 and Spring Shell 4.0.4.

## Setup

1. Install JDK 27 with `winget install EclipseAdoptium.Temurin.27.JDK`, then open a new terminal.
   `java -version` should report 27. `mvnw` also needs `JAVA_HOME` or `java` on your `PATH`.
2. Copy `application-local.yaml.example` to `application-local.yaml` and add your session cookie.
   To use the `AOC_SESSION` environment variable instead, remove the `session` line from that file
   (or don't create the file).

## Run

    .\run.ps1

This builds the jar and opens the menu, where you choose a day and then a part. Run it from
Windows Terminal or PowerShell.

In IntelliJ, set the project SDK to 27. In the run configuration, enable **Emulate terminal in output
console**, add the VM option `--enable-native-access=ALL-UNNAMED`, and keep the working directory
set to the project folder.

Tests: `.\mvnw.cmd test`

## Puzzle inputs

Inputs are read from `inputs/2026/dayNN.txt`, relative to the working directory. A missing file is
downloaded once and saved there. To download it again, delete the file. Nothing is requested before
a puzzle unlocks (midnight EST, 05:00 UTC), and failed responses are not saved.

`inputs/` is git-ignored because Advent of Code asks people not to publish their inputs.

## Adding a solution

Copy `src/main/java/dev/aoc/solution/days/Day01.java` to `DayNN.java`, then change the class name,
the `day()` value and the messages. `@Component` registers it automatically.

`PuzzleInput` provides `text()` and `lines()`. Leading whitespace is kept and trailing line breaks
are removed.

## Settings

Defaults are in `src/main/resources/application.yaml`. `aoc.days` is 12, matching the 2025 event;
change it if 2026 turns out to be different.
