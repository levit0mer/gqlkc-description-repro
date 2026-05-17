#!/usr/bin/env bash
set -euo pipefail

echo "Running codegen..."
npx graphql-codegen --config codegen.yml

echo "Diffing generated vs expected..."
if ! diff -u expected/Schema.kt generated/Schema.kt; then
  echo
  echo "✗ generated/Schema.kt does not match expected/Schema.kt"
  echo "  See README §Investigation for details."
  exit 1
fi
echo "✓ generated output matches expected"
