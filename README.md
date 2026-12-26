# Proofed Bank

An Android banking demo with a local mock server, a fixed Orchard runner, and a verified Dafny checker.

The mock server returns json-render JSON. The client draws the Orchard primitives `Stack`, `Overlay`, `Text`, `Image`, `Button`, `List`, and `Field`, plus `Slider`. Unknown types are skipped. A new component is JSON made from those primitives. Dafny does not case on component names or screens. It checks that a received screen has real ids, that an event id was on the current screen, that a ranged value sits in the described range, and that the bank rule for that action still holds.

Slider is not an Orchard primitive. A typed Field is not a slider, so the bank range controls are a real `Slider`.

The mock server and the network are unproved.

A brand new primitive, such as a chart or a video decoder, would still need a client change.

A parallel Blood app lives in `blood/`. See `blood/README.md`. The Dafny app is unchanged.

## What is proved

`dafny verify dafny/Checker.dfy --verify-included-files` checks the included modules, including the JSON parser and the screen and event checker.

The checker rejects a bad child id, a missing event id, a disabled action, a value outside the described range, and an action that would break a bank rule. A rejected action leaves the bank unchanged. An allowed action updates the app and produces the next screen JSON.

The proof is about the Dafny source. Dafny’s Java backend, `DafnyRuntime.jar`, the Kotlin runner, Compose, Android, the mock server, and the network remain trusted.

## Pull the repo

```bash
git clone https://github.com/colbyharrison/proofed-ui.git
cd proofed-ui
git checkout cursor/mock-server-json-render-4de5
```

## Verify the Dafny core

Install [Dafny 4.11.0](https://github.com/dafny-lang/dafny/releases/tag/v4.11.0) and put `dafny` on your `PATH`. Then:

```bash
dafny verify dafny/Checker.dfy --verify-included-files
```

## Run the mock server

```bash
./scripts/compile-dafny.sh
./scripts/mock-server.sh
```

The server listens on `http://127.0.0.1:8765`. The Android emulator reaches it at `http://10.0.2.2:8765`.

## Build or run the app

```bash
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

The emulator reaches the mock server at `http://10.0.2.2:8765`. If you prefer `127.0.0.1`, run `adb reverse tcp:8765 tcp:8765` and set `PROOFED_MOCK=http://127.0.0.1:8765`.

Open **Proofed Bank**. Home comes from the mock server. Open Notice for a component that exists only in mock JSON. Open Deals and move Minimum bonus. The mock server describes that Slider with max 100; Dafny still rejects a value above 50. Tap Broken screen on Notice to see Dafny reject a bad payload.
