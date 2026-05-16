#!/usr/bin/env bash
set -euo pipefail
npx graphql-codegen --config codegen.yml
if ! diff -u expected/Schema.kt generated/Schema.kt; then
  echo
  echo "✗ generated/Schema.kt does not match expected/Schema.kt"
  echo "  See README §Bug for details."
  exit 1
fi
echo "✓ generated output matches expected"
