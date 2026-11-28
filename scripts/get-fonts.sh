#!/usr/bin/env bash
# Ensures the Vazirmatn fonts (the app's fixed font) exist in res/font.
# Removes any stray non-font file (Android fails the build on names like "_" or ".gitkeep").
set -euo pipefail
D="$(cd "$(dirname "$0")/.." && pwd)/app/src/main/res/font"; mkdir -p "$D"
find "$D" -type f ! -name 'vazirmatn_*.ttf' -print -delete
for w in Regular Medium Bold; do
  f="$D/vazirmatn_${w,,}.ttf"
  if [ ! -s "$f" ] || [ "$(stat -c%s "$f")" -lt 50000 ]; then
    curl -fsSL "https://raw.githubusercontent.com/rastikerdar/vazirmatn/v33.003/fonts/ttf/Vazirmatn-$w.ttf" -o "$f"
  fi
  [ "$(stat -c%s "$f")" -gt 50000 ] || { echo "Bad font: $f"; exit 1; }
done
ls -l "$D"
