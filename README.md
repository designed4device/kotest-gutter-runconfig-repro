# Kotest gutter run-config reproducer

Minimal Maven + Kotlin + Kotest project to reproduce IntelliJ Kotest plugin
creating a new run configuration on every gutter click (even when an identical
config already exists).

## Setup

1. Open this directory in IntelliJ.
2. Install the Kotest plugin (`6.1.20-2026.1.1` or whatever Marketplace shows as latest).
3. Ensure Maven import succeeds.

## Reproduce

1. Open `GutterRunConfigReproTest.kt`.
2. Click the gutter run icon on the class (or the test).
3. Note the created Kotest run configuration name.
4. Click the same gutter icon again without changing anything.
5. Observe a new config named `… (1)`, then `… (2)`, etc.

Expected: reuse the existing config.  
Actual: a new temporary config each time.
