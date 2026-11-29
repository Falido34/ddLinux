#!/usr/bin/env bash
# Build the Android ARM64 PRoot executable and its ELF loaders from source.
# PRoot is GPL-2.0; talloc is LGPL-3.0. See docs/PROOT_BUILD_NOTES.md.
set -euo pipefail

: "${ANDROID_NDK_ROOT:?Set ANDROID_NDK_ROOT to an installed Android NDK}"
API="${ANDROID_API:-28}"
HOST_TAG="${HOST_TAG:-linux-x86_64}"
PROOT_COMMIT="7266fb3e8516535682f5a9c8f3a7e70f6506eddb"
TALLOC_VERSION="2.4.3"
TALLOC_SHA256="dc46c40b9f46bb34dd97fe41f548b0e8b247b77a918576733c528e83abd854dd"
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
WORK="$ROOT/.runtime-build"
TOOLCHAIN="$ANDROID_NDK_ROOT/toolchains/llvm/prebuilt/$HOST_TAG/bin"
CC="$TOOLCHAIN/aarch64-linux-android${API}-clang"
AR="$TOOLCHAIN/llvm-ar"
OUT="$ROOT/app/src/main/jniLibs/arm64-v8a"
mkdir -p "$WORK" "$OUT"
test -x "$CC" || { echo "NDK clang missing: $CC" >&2; exit 1; }

# Build the pinned talloc release as a static archive for Android ARM64.
TALLOC="$WORK/talloc"
mkdir -p "$TALLOC/src"
if [ ! -f "$TALLOC/src/configure" ]; then
  curl -fL "https://www.samba.org/ftp/talloc/talloc-$TALLOC_VERSION.tar.gz" -o "$TALLOC/talloc.tar.gz"
  echo "$TALLOC_SHA256  $TALLOC/talloc.tar.gz" | sha256sum -c -
  tar -xzf "$TALLOC/talloc.tar.gz" --strip-components=1 -C "$TALLOC/src"
fi
(
  cd "$TALLOC/src"
  make distclean >/dev/null 2>&1 || true
  CC="$CC" ./configure build --disable-rpath --disable-python --cross-compile \
    --cross-answers="$ROOT/runtime/talloc-answers.txt"
  mkdir -p "$TALLOC/lib" "$TALLOC/include"
  "$AR" rcs "$TALLOC/lib/libtalloc.a" bin/default/talloc*.o
  cp talloc.h "$TALLOC/include/"
  # talloc source tarball does not ship a COPYING file; bundle the canonical license below.
)

# Fetch the exact Termux-maintained PRoot source revision; never use a binary release.
PROOT="$WORK/proot"
if [ ! -d "$PROOT/.git" ]; then
  git clone https://github.com/termux/proot.git "$PROOT"
fi
git -C "$PROOT" fetch --quiet origin "$PROOT_COMMIT"
git -C "$PROOT" checkout --quiet --detach "$PROOT_COMMIT"
# Some source snapshots omit this documentation-generated header from the
# working tree; restore it directly from the pinned Git object before compiling.
mkdir -p "$PROOT/src/cli"
git -C "$PROOT" show "$PROOT_COMMIT:src/cli/cli.h" > "$PROOT/src/cli/cli.h"
test -s "$PROOT/src/cli/cli.h" || { echo "Missing generated PRoot CLI header" >&2; exit 1; }
# Android/Bionic uses strcmp and memset in this source file; ensure string.h
# is present without relying on a fragile unified-diff hunk.
python3 - "$PROOT/src/extension/ashmem_memfd/ashmem_memfd.c" <<'PY'
import pathlib, sys
p = pathlib.Path(sys.argv[1])
s = p.read_text()
if "#include <string.h>" not in s:
    marker = "#include <stdlib.h>\n"
    if marker not in s:
        raise SystemExit("Cannot locate stdlib include in ashmem_memfd.c")
    s = s.replace(marker, marker + "#include <string.h>\n", 1)
    p.write_text(s)
PY

make -C "$PROOT/src" \
  CC="$CC" CROSS_COMPILE="$TOOLCHAIN/llvm-" \
  CPPFLAGS="-D_FILE_OFFSET_BITS=64 -D_GNU_SOURCE -I$PROOT/src -I$TALLOC/include" LDFLAGS="-L$TALLOC/lib -ltalloc -Wl,-z,noexecstack" \
  PROOT_UNBUNDLE_LOADER=. V=1 proot

install -m 0755 "$PROOT/src/proot" "$OUT/libproot.so"
install -m 0755 "$PROOT/src/loader/loader" "$OUT/libproot-loader.so"
if [ -f "$PROOT/src/loader/loader-m32" ]; then
  install -m 0755 "$PROOT/src/loader/loader-m32" "$OUT/libproot-loader32.so"
fi

# Preserve the exact licenses and source revision used to create the APK payload.
LICENSES="$ROOT/app/src/main/assets/licenses"
mkdir -p "$LICENSES"
cp "$PROOT/COPYING" "$LICENSES/PROOT-COPYING"
cp "$ROOT/runtime/TALLOC-LICENSE.txt" "$LICENSES/TALLOC-LICENSE.txt"
printf '%s\n' "$PROOT_COMMIT" > "$LICENSES/PROOT-COMMIT"
printf '%s\n' "$TALLOC_VERSION $TALLOC_SHA256" > "$LICENSES/TALLOC-SOURCE"
READELF="$TOOLCHAIN/llvm-readelf"
test -x "$READELF" || { echo "llvm-readelf missing: $READELF" >&2; exit 1; }
ELF_DESCRIPTION="$(file "$OUT/libproot.so")"
echo "$ELF_DESCRIPTION"
grep -qi "aarch64" <<< "$ELF_DESCRIPTION" || {
  echo "PRoot output is not an AArch64 ELF" >&2; "$READELF" -h "$OUT/libproot.so" >&2; exit 1;
}
if "$READELF" -d "$OUT/libproot.so" | grep -q "libtalloc"; then
  echo "Unexpected dynamic libtalloc dependency; talloc must be statically linked" >&2
  exit 1
fi
test -s "$OUT/libproot-loader.so"
file "$OUT"/*.so