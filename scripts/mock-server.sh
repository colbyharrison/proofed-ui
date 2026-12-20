#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
OUT="$ROOT/mock-server/out"
RUNTIME="$ROOT/app/libs/DafnyRuntime.jar"

if [[ ! -f "$RUNTIME" ]]; then
  echo "Missing $RUNTIME. Run ./scripts/compile-dafny.sh first." >&2
  exit 1
fi

mkdir -p "$OUT"
mapfile -t SOURCES < <(find "$ROOT/app/src/main/dafny-java" -name '*.java')
javac --release 17 -cp "$RUNTIME" -d "$OUT" "${SOURCES[@]}" "$ROOT/mock-server/ScreenHost.java"

export MOCK_CLASSPATH="$OUT:$RUNTIME"
export MOCK_PORT="${MOCK_PORT:-8765}"
exec python3 "$ROOT/mock-server/mock_server.py"
