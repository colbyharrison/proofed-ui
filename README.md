# Proofed ledger

A small Android account ledger. The Compose screen shows the balance and turns taps into events. Deposit, withdraw, undo, and the rule that the balance never goes negative live in verified Dafny.

## What is proved

`dafny verify dafny/Ledger.dfy` checks:

- the balance never goes negative
- withdraw fails and leaves state unchanged when the amount exceeds the balance
- a successful deposit or withdraw changes the balance by exactly the amount
- undo restores the previous state
- amounts must be positive

The Android wrapper checks that an amount is a positive integer before it calls the generated Java. The Compose UI does not contain those rules.

Trusted boundary: Dafny’s Java backend, `DafnyRuntime.jar`, the Kotlin wrapper, and Android itself. The proof is about the Dafny core, not the screen.

## Pull the repo

```bash
git clone https://origin.cursor.com/git/colbyharrison91/proofed-ui.git
cd proofed-ui
```

## Verify the Dafny core

Install [Dafny 4.11.0](https://github.com/dafny-lang/dafny/releases/tag/v4.11.0) and put `dafny` on your `PATH`. Then:

```bash
dafny verify dafny/Ledger.dfy
```

A successful run ends with `0 errors`.

To regenerate the Java that the app calls:

```bash
./scripts/compile-dafny.sh
```

That script verifies first, translates `dafny/Ledger.dfy` to Java, and copies the generated classes plus `DafnyRuntime.jar` into the Android module.

## Build or run the app

Install JDK 17 or newer and an Android SDK with platform 35 and build-tools 35. Set `ANDROID_HOME`, or create `local.properties`:

```properties
sdk.dir=/path/to/android-sdk
```

Build a debug APK:

```bash
./gradlew assembleDebug
```

The APK is `app/build/outputs/apk/debug/app-debug.apk`.

Run the wrapper tests:

```bash
./gradlew testDebugUnitTest
```

Install on a connected device or emulator:

```bash
./gradlew installDebug
```

Then open **Proofed Ledger**. Enter a positive amount, then Deposit, Withdraw, or Undo.

## Layout

- `dafny/Ledger.dfy` — verified ledger core
- `app/src/main/dafny-java/` — Java translated from that core
- `app/libs/DafnyRuntime.jar` — Dafny Java runtime
- `app/src/main/java/proofed/ledger/LedgerClient.kt` — input-checking wrapper
- `app/src/main/java/proofed/ledger/LedgerScreen.kt` — Compose UI
