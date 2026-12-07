#!/usr/bin/env bash
set -euo pipefail
if [[ "$(uname -m)" != "aarch64" ]]; then
  echo "Use ./gradlew :app:assembleDebug on non-ARM64 Linux." >&2
  exit 2
fi
TASK_TMP_ROOT="${TMPDIR:-/tmp}"
AAPT2_DIR="${TASK_TMP_ROOT%/}/fifth-edition-aapt2-36.0.0"
AAPT2_PATH="$AAPT2_DIR/aapt2"
AAPT2_URL="https://github.com/Commit451/android-arm-build-tools/releases/download/platform-tools-36.0.0/aapt2"
AAPT2_SHA256="7512ff7e381bea6fd310b6f6e347422c8fda21e07c6e3f0162742e95eb9d7f98"
mkdir -p "$AAPT2_DIR"
if [[ ! -x "$AAPT2_PATH" ]] || [[ "$(sha256sum "$AAPT2_PATH" 2>/dev/null | cut -d ' ' -f 1 || true)" != "$AAPT2_SHA256" ]]; then
  DOWNLOAD_PATH="$AAPT2_DIR/aapt2.download"
  curl -fL --retry 2 "$AAPT2_URL" -o "$DOWNLOAD_PATH"
  printf '%s  %s\n' "$AAPT2_SHA256" "$DOWNLOAD_PATH" | sha256sum -c -
  chmod 755 "$DOWNLOAD_PATH"
  mv "$DOWNLOAD_PATH" "$AAPT2_PATH"
fi
"$AAPT2_PATH" version
./gradlew --no-daemon --console=plain -Pandroid.aapt2FromMavenOverride="$AAPT2_PATH" :app:assembleDebug
