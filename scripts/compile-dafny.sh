#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
DAFNY="${DAFNY:-dafny}"
OUT="$ROOT/dafny/Ledger"
GEN="$ROOT/app/src/main/dafny-java/proofed/ledger/dafny"
RUNTIME_JAR="${DAFNY_RUNTIME_JAR:-}"

"$DAFNY" verify "$ROOT/dafny/Ledger.dfy"
"$DAFNY" translate java "$ROOT/dafny/Ledger.dfy" --output "$OUT"

mkdir -p "$GEN" "$ROOT/app/libs"
cp "$ROOT/dafny/Ledger-java/proofed/ledger/dafny/Ledger.java" "$GEN/Ledger.java"
cp "$ROOT/dafny/Ledger-java/proofed/ledger/dafny/Snapshot.java" "$GEN/Snapshot.java"

if [[ -z "$RUNTIME_JAR" ]]; then
  if [[ -f "$ROOT/dafny/Ledger-java/DafnyRuntime.jar" ]]; then
    RUNTIME_JAR="$ROOT/dafny/Ledger-java/DafnyRuntime.jar"
  elif command -v dafny >/dev/null 2>&1; then
    DAFNY_HOME="$(dirname "$(readlink -f "$(command -v dafny)" 2>/dev/null || command -v dafny)")"
    if [[ -f "$DAFNY_HOME/DafnyRuntime.jar" ]]; then
      RUNTIME_JAR="$DAFNY_HOME/DafnyRuntime.jar"
    fi
  fi
fi

if [[ -z "$RUNTIME_JAR" || ! -f "$RUNTIME_JAR" ]]; then
  echo "DafnyRuntime.jar not found. Set DAFNY_RUNTIME_JAR to the runtime that ships with Dafny." >&2
  exit 1
fi

cp "$RUNTIME_JAR" "$ROOT/app/libs/DafnyRuntime.jar"
echo "Compiled verified Dafny to Java under app/src/main/dafny-java and app/libs."
