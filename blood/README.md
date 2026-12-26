# Proofed Bank in Blood

A parallel Proofed Bank app. The Blood core owns the bank rules. The native Blood UI draws what the core decides and sends taps and edits back.

This folder does not change the Dafny app.

## Pull this branch

```bash
git clone https://github.com/colbyharrison/proofed-ui.git
cd proofed-ui
git checkout cursor/blood-bank-39de
```

## What the bank does

Accounts, deposit, withdraw, transfer, holds, capture, release, daily limit, next day, undo, and close. Amounts and daily limits must be positive. A hold reduces available funds without changing the balance. Withdraw, transfer, and capture refuse when funds or the daily limit forbid them. Close requires a zero balance and no holds. Undo restores the previous bank model.

## What Blood checks

- Refinement types: `Positive` and `Id` reject zero. The compiler rejects a zero literal. Other values are checked at runtime with `.check`.
- Runtime contracts: `available` never exceeds the balance, and `can_undo` matches the history length. These run while the program runs. They are not proofs.
- Tests: unit tests for the bank and app, a property test that random operations keep the bank valid, and UI tests that tap the drawn screen.
- Model checking: a finite one-account model (daily limit 2, amounts of 1, one hold, day 0 or 1, undo depth 1). A finished search can return `Proved` for that model only.

The Blood compiler, runtime, `std`, `pkg/ui`, the GPU host, and the OS stay trusted.

## Run it

Install [Blood 0.0.23](https://github.com/anomalyco/blood). On Linux the native UI also needs Clang 19, wgpu-native v29, and the usual Wayland/X11 development libraries.

Blood 0.0.23 compiles external packages with `-fno-gnu-inline-asm`, which the released Linux UI host cannot use. Point `BLOOD_CC` at the wrapper in this folder:

```bash
cd blood
export BLOOD_CC="$PWD/blood-cc"
blood test
blood run
```

`blood run` opens a desktop window titled Proofed Bank.

This VM had no Android emulator, so the desktop UI is the one that ran here.
