# Proofed Bank

An Android banking app whose rules, parsing, money formatting, json-render screen JSON, and event handling live in verified Dafny. The Compose UI is a thin json-render client: it parses the JSON tree of named components and draws Stack, Grid, Card, Heading, Text, Badge, Progress, Button, Input, Slider, Drawer, Separator, Alert, and Video. A tap sends the control's tap id back. A field edit sends the field id and text. A slider sends the slider id and value. The UI does not format money, hide buttons, choose the next page, or decide whether an action is allowed.

After this client exists, a new screen is a new JSON description, or a Dafny change that emits that JSON. Kotlin and Compose stay the same unless the catalog itself grows.

## What is proved

`dafny verify dafny/App.dfy --verify-included-files` checks the included modules:

- `dafny/Parse.dfy` — amounts and ids are accepted only as positive decimal strings
- `dafny/Format.dfy` — non-negative integers become decimal text
- `dafny/Bank.dfy` — multi-account bank laws
- `dafny/Json.dfy` — JSON values and serialization
- `dafny/Screen.dfy` — json-render spec types, catalog names, and JSON emission
- `dafny/App.dfy` — screen JSON, field edits, slider values, and tap handling

Bank laws:

- every account balance stays non-negative
- holds never exceed the balance; available funds are balance minus holds
- withdraw, transfer, and hold capture fail and leave state unchanged when funds, account status, or the daily limit forbid them
- a successful transfer conserves the bank total
- a closed account has zero balance and no holds
- undo restores the previous bank model
- amounts and daily limits must be positive

Screen and event laws:

- `GetScreen` returns a spec whose root is `page` and whose heading is `Proofed Bank`
- `GetScreenJson` serializes that spec to a JSON object
- nav taps are enabled when no sheet is open
- a Drawer is present exactly when the core has a sheet open
- Home offers New account when no sheet is open
- unknown field ids leave the form text unchanged
- unknown slider ids leave slider state unchanged
- a tap for a missing or disabled button leaves the app unchanged
- navigation taps that the current screen offers move to the described page

The proof is about the Dafny source. Dafny’s Java backend, `DafnyRuntime.jar`, the Kotlin boundary, Compose, and Android remain trusted. The UI does not reimplement those rules.

The Video component is described as a poster, overlay text, and play/pause state. Video pixels, animation frames, continuous gestures, custom drawing, and accessibility beyond the captions are outside the proof.

json-render `$state`, `$bindState`, `repeat`, `visible`, and `watch` are unused. The core emits a fully resolved tree with literal props. The client draws that tree and sends events back.

## Pull the repo

```bash
git clone https://github.com/colbyharrison/proofed-ui.git
cd proofed-ui
git checkout cursor/json-render-client-04b2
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

Then open **Proofed Bank**. Use Accounts for the ledger, Deals for mixed listings, a bonus slider, deal detail, a term slider, a product clip, and an apply sheet. Open Bounds to see the described video region and the overlay sample. Open Help for a layout that exists only as json-render JSON from Dafny.

## Layout

- `dafny/Parse.dfy`, `dafny/Format.dfy`, `dafny/Bank.dfy`, `dafny/Json.dfy`, `dafny/Screen.dfy`, `dafny/App.dfy` — verified core
- `app/src/main/dafny-java/` — Java translated from that core
- `app/libs/DafnyRuntime.jar` — Dafny Java runtime
- `app/src/main/java/proofed/ledger/BankClient.kt` — JSON boundary
- `app/src/main/java/proofed/ledger/JsonRenderScreen.kt` — Compose json-render renderer
