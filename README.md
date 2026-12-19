# Proofed Bank

An Android banking app whose rules, parsing, and screen state machine live in verified Dafny. The Compose UI displays the verified view and turns taps into events.

## What is proved

`dafny verify dafny/App.dfy --verify-included-files` checks the included modules:

- `dafny/Parse.dfy` — amounts and ids are accepted only as positive decimal strings
- `dafny/Bank.dfy` — multi-account bank laws
- `dafny/App.dfy` — form text, navigation events, and command dispatch

Bank laws:

- every account balance stays non-negative
- holds never exceed the balance; available funds are balance minus holds
- withdraw, transfer, and hold capture fail and leave state unchanged when funds, account status, or the daily limit forbid them
- a successful transfer conserves the bank total
- a closed account has zero balance and no holds
- undo restores the previous bank model
- amounts and daily limits must be positive

The proof is about the Dafny source. Dafny’s Java backend, `DafnyRuntime.jar`, the Kotlin boundary, Compose, and Android remain trusted. The UI does not reimplement those rules.

## Pull the repo

```bash
git clone https://origin.cursor.com/git/colbyharrison91/proofed-ui.git
cd proofed-ui
```

## Verify the Dafny core

Install [Dafny 4.11.0](https://github.com/dafny-lang/dafny/releases/tag/v4.11.0) and put `dafny` on your `PATH`. Then:

```bash
dafny verify dafny/App.dfy --verify-included-files
```

A successful run ends with `0 errors`.

To regenerate the Java that the app calls:

```bash
./scripts/compile-dafny.sh
```

That script verifies first, translates `dafny/App.dfy` to Java, and copies the generated classes plus `DafnyRuntime.jar` into the Android module.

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

Run the boundary tests:

```bash
./gradlew testDebugUnitTest
```

Install on a connected device or emulator:

```bash
./gradlew installDebug
```

Then open **Proofed Bank**. Create an account, deposit, withdraw, place holds, transfer, and undo.

## Layout

- `dafny/Parse.dfy`, `dafny/Bank.dfy`, `dafny/App.dfy` — verified core
- `app/src/main/dafny-java/` — Java translated from that core
- `app/libs/DafnyRuntime.jar` — Dafny Java runtime
- `app/src/main/java/proofed/ledger/BankClient.kt` — type conversion boundary
- `app/src/main/java/proofed/ledger/BankAppScreen.kt` — Compose UI
