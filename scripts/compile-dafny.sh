#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
DAFNY="${DAFNY:-dafny}"
OUT="$ROOT/dafny/App"
GEN="$ROOT/app/src/main/dafny-java"
RUNTIME_JAR="${DAFNY_RUNTIME_JAR:-}"

"$DAFNY" verify "$ROOT/dafny/App.dfy" --verify-included-files
"$DAFNY" translate java "$ROOT/dafny/App.dfy" --output "$OUT"

rm -rf "$GEN"
mkdir -p "$GEN" "$ROOT/app/libs"

# Copy generated application and library modules. Runtime sources stay out;
# the app links DafnyRuntime.jar instead.
(
  cd "$ROOT/dafny/App-java"
  find . -name '*.java' ! -path './dafny/*' ! -path './_System/*' ! -path './App.java' -print0 |
    while IFS= read -r -d '' file; do
      mkdir -p "$GEN/$(dirname "$file")"
      cp "$file" "$GEN/$file"
    done
)

if [[ -z "$RUNTIME_JAR" ]]; then
  if [[ -f "$ROOT/dafny/App-java/DafnyRuntime.jar" ]]; then
    RUNTIME_JAR="$ROOT/dafny/App-java/DafnyRuntime.jar"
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
