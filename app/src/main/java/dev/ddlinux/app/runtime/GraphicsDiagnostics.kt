package dev.ddlinux.app.runtime

/**
 * Read-only inventory of graphics and audio programs visible inside the Arch rootfs.
 * It does not start a desktop or claim Android GPU passthrough.
 */
object GraphicsDiagnostics {
    const val COMMAND = """
echo '=== DDLINUX GRAPHICS DIAGNOSTIC ==='
echo '[DISPLAY / WAYLAND]'
command -v weston || echo 'MISSING weston'
command -v weston-info || echo 'MISSING weston-info'
command -v wayfire || echo 'MISSING wayfire'
command -v kwin_wayland || echo 'MISSING kwin_wayland'
command -v startplasma-wayland || echo 'MISSING startplasma-wayland'
command -v gamescope || echo 'MISSING gamescope'
command -v Xwayland || echo 'MISSING Xwayland'
command -v Xvfb || echo 'MISSING Xvfb'
echo
echo '[AUDIO]'
command -v pipewire || echo 'MISSING pipewire'
command -v pulseaudio || echo 'MISSING pulseaudio'
command -v pactl || echo 'MISSING pactl'
command -v pw-cli || echo 'MISSING pw-cli'
echo
echo '[GPU / GRAPHICS]'
command -v vulkaninfo || echo 'MISSING vulkaninfo'
command -v glxinfo || echo 'MISSING glxinfo'
command -v eglinfo || echo 'MISSING eglinfo'
command -v glmark2 || echo 'MISSING glmark2'
[ -e /dev/dri ] && ls -ld /dev/dri || echo 'DEVICE MISSING /dev/dri'
[ -e /dev/kgsl-3d0 ] && ls -l /dev/kgsl-3d0 || echo 'DEVICE MISSING /dev/kgsl-3d0'
[ -e /dev/mali0 ] && ls -l /dev/mali0 || echo 'DEVICE MISSING /dev/mali0'
[ -e /dev/fb0 ] && ls -l /dev/fb0 || echo 'DEVICE MISSING /dev/fb0'
echo
echo '[LIBRARIES]'
ls -ld /usr/lib/libwayland-server.so* 2>/dev/null || echo 'MISSING Wayland server libraries'
ls -ld /usr/lib/libEGL.so* 2>/dev/null || echo 'MISSING EGL libraries'
ls -ld /usr/lib/libvulkan.so* 2>/dev/null || echo 'MISSING Vulkan libraries'
ls -ld /usr/lib/dri 2>/dev/null || echo 'MISSING Mesa DRI directory'
echo
echo '[ROOTFS]'
uname -m
cat /etc/os-release 2>/dev/null | head -n 4
echo '=== END DIAGNOSTIC ==='
"""
}
