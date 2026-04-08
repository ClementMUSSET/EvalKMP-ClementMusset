# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

---

## Project: EvalKMPClementMusset

Kotlin Multiplatform project targeting Android and Desktop (JVM), built with Compose Multiplatform.

---

## Commands

```bash
./gradlew clean build                    # Full build (all targets)
./gradlew :composeApp:run                # Run Desktop JVM version
./gradlew :composeApp:assembleDebug      # Build Android APK
./gradlew :composeApp:allTests           # All tests
./gradlew :composeApp:testDebugUnitTest  # Android unit tests only
./gradlew :composeApp:commonTest         # Shared (commonMain) tests
```

On Windows use `.\gradlew.bat` instead of `./gradlew`.

---

## Architecture

Single Gradle module (`:composeApp`) with three source sets:

- **`commonMain`** — Shared UI and logic. All Compose screens go here. Uses `expect` declarations for platform-specific behavior (`Platform.kt`).
- **`androidMain`** — `actual` implementations for Android + `MainActivity` entry point.
- **`jvmMain`** — `actual` implementations for Desktop + `main.kt` window entry point.
- **`commonTest`** — Shared unit tests using `kotlin.test`.

**Expect/Actual pattern:** `Platform.kt` in `commonMain` declares `expect interface Platform` and `expect fun getPlatform(): Platform`. Each target provides its `actual` implementation in its respective source set.

**Dependency versions** are centralized in `gradle/libs.versions.toml`:
- Kotlin 2.3.20, Compose Multiplatform 1.10.3
- Android: compileSdk 36, minSdk 28, targetSdk 36
