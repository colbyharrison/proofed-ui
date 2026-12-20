#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
DAFNY="${DAFNY:-dafny}"
OUT="$ROOT/dafny/Checker"
GEN="$ROOT/app/src/main/dafny-java"
RUNTIME_JAR="${DAFNY_RUNTIME_JAR:-}"

"$DAFNY" verify "$ROOT/dafny/Checker.dfy" --verify-included-files
"$DAFNY" translate java "$ROOT/dafny/Checker.dfy" --output "$OUT"

rm -rf "$GEN"
mkdir -p "$GEN" "$ROOT/app/libs"

# Copy generated application and library modules. Runtime sources stay out;
# the app links DafnyRuntime.jar instead.
(
  cd "$ROOT/dafny/Checker-java"
  find . -name '*.java' ! -path './dafny/*' ! -path './_System/*' -print0 |
    while IFS= read -r -d '' file; do
      mkdir -p "$GEN/$(dirname "$file")"
      cp "$file" "$GEN/$file"
    done
)

if [[ -z "$RUNTIME_JAR" ]]; then
  if [[ -f "$ROOT/dafny/Checker-java/DafnyRuntime.jar" ]]; then
    RUNTIME_JAR="$ROOT/dafny/Checker-java/DafnyRuntime.jar"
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

# Extern modules generate _ExternBase___default; App.java still calls __default.
cat > "$GEN/proofed/ledger/dafny/__default.java" <<'EOF'
package proofed.ledger.dafny;

/**
 * Dafny's Java backend emits module constants as calls to {@code __default}.
 * For an extern module it generates {@code _ExternBase___default} instead, so
 * this adapter supplies the class those calls expect.
 */
public class __default extends _ExternBase___default {
}
EOF

echo "Compiled verified Dafny to Java under app/src/main/dafny-java and app/libs."

