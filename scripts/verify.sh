#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
DAFNY="${DAFNY:-dafny}"
"$DAFNY" verify "$ROOT/dafny/Checker.dfy" --verify-included-files
