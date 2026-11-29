package dev.ddlinux.app.runtime

import android.os.Build

/**
 * Android 10+ blocks direct exec() of files stored in an app's private data directory.
 * DroidDeck starts its bundled PIE executables through Android's linker instead.
 */
object HostExecutable {
    fun command(path: String, vararg args: String): List<String> =
        if (Build.VERSION.SDK_INT >= 29) {
            listOf("/system/bin/linker64", path) + args
        } else {
            listOf(path) + args
        }
}