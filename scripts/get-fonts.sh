#!/usr/bin/env bash
# Downloads Vazirmatn (the app's fixed font) into res/font if not already committed.
set -euo pipefail
D="$(dirname "$0")/../app/src/main/res/font"; mkdir -p "$D"
for w in Regular Medium Bold; do
  f="$D/vazirmatn_${w,,}.ttf"
  [ -s "$f" ] || curl -fsSL "https://raw.githubusercontent.com/rastikerdar/vazirmatn/v33.003/fonts/ttf/Vazirmatn-$w.ttf" -o "$f"
done
ls -l "$D"
