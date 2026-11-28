package dev.ddlinux.app.runtime

/**
 * Read-only inventory of the Linux graphics stack.
 * This deliberately does not install packages or claim that a host GPU is exposed to PRoot.
 */
object GraphicsDiagnostics {
    const val COMMAND = """
echo '=== DDLINUX GRAPHICS DIAGNOSTIC ==='
echo '[DISPLAY / WAYLAND]'
for c in weston weston-info wayfire kwin_wayland startplasma-wayland gamescope Xwayland Xvfb; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[AUDIO]'
for c in pipewire pulseaudio pactl pw-cli; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "$c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
echo
echo '[GPU / GRAPHICS]'
for c in vulkaninfo glxinfo eglinfo glmark2; do
  if command -v "${'" >/dev/null 2>&1; then printf 'FOUND  %s: ' "$c"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c" >/dev/null 2>&1; then printf 'FOUND  %s: ' "${'"; command -v "$c"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; command -v "${'"; else printf 'MISSING %s\n' "$c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; else printf 'MISSING %s\n' "${'"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}c"; fi
done
for p in /dev/dri /dev/kgsl-3d0 /dev/mali0 /dev/fb0; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'DEVICE MISSING %s\n' "$p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'DEVICE MISSING %s\n' "${'"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "$p" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[LIBRARIES]'
for p in /usr/lib/libwayland-server.so* /usr/lib/libEGL.so* /usr/lib/libvulkan.so* /usr/lib/dri; do
  if [ -e "${'" ]; then ls -ld "$p"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p" ]; then ls -ld "${'"; else printf 'MISSING %s\n' "$p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; else printf 'MISSING %s\n' "${'"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
}p"; fi
done
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
