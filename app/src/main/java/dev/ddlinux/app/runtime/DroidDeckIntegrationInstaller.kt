package dev.ddlinux.app.runtime

import android.content.Context
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

/** Installs DroidDeck's runtime scripts separately from the KDE package. */
object DroidDeckIntegrationInstaller {
    private const val ASSET_ROOT = "droiddeck-runtime"
    private val required = listOf(
        "droiddeck-desktop", "droiddeck-desktop-gpu", "droiddeck-gpu",
        "droiddeck-desktop-games", "droiddeck-desktop-programs",
        "droiddeck-desktop-window-rules", "droiddeck-pipewire",
        "droiddeck-open", "droiddeck-pad-defaults",
        "droiddeck-library-perms", "droiddeck-diversion-stub"
    )

    fun install(context: Context, rootfs: File): List<String> {
        if (!rootfs.isDirectory) throw IOException("Rootfs Arch Linux não encontrado.")
        val bin = File(rootfs, "usr/local/bin")
        if (!bin.exists() && !bin.mkdirs()) throw IOException("Não foi possível criar /usr/local/bin.")
        val copied = mutableListOf<String>()

        fun copyTree(assetPath: String, destination: File) {
            val children = context.assets.list(assetPath) ?: emptyArray()
            if (children.isNotEmpty()) {
                if (!destination.exists() && !destination.mkdirs())
                    throw IOException("Não foi possível criar diretório: " + destination.path)
                for (child in children) copyTree("$assetPath/$child", File(destination, child))
            } else {
                context.assets.open(assetPath).use { input ->
                    destination.parentFile?.let {
                        if (!it.exists() && !it.mkdirs()) throw IOException("Não foi possível criar diretório: " + it.path)
                    }
                    val temporary = File(destination.parentFile, destination.name + ".ddtmp")
                    FileOutputStream(temporary).use { output -> input.copyTo(output); output.fd.sync() }
                    if (destination.exists() && !destination.delete())
                        throw IOException("Não foi possível substituir: " + destination.name)
                    if (!temporary.renameTo(destination))
                        throw IOException("Não foi possível instalar: " + destination.name)
                    destination.setExecutable(true, false)
                    copied += destination.name
                }
            }
        }

        val commands = context.assets.list("$ASSET_ROOT/bin") ?: emptyArray()
        if (commands.isEmpty()) throw IOException("O APK não contém a camada de integração DroidDeck.")
        for (name in commands) copyTree("$ASSET_ROOT/bin/$name", File(bin, name))

        val desktopFiles = context.assets.list("$ASSET_ROOT/desktop") ?: emptyArray()
        for (name in desktopFiles) {
            if (name.startsWith("droiddeck-") || name == "kwin_wayland_wrapper")
                copyTree("$ASSET_ROOT/desktop/$name", File(bin, name))
        }

        val missing = required.filter { !File(bin, it).isFile }
        if (missing.isNotEmpty())
            throw IOException("Camada DroidDeck incompleta; ausentes: " + missing.joinToString())
        required.forEach { File(bin, it).setExecutable(true, false) }
        return copied.distinct().sorted()
    }

    fun isInstalled(rootfs: File): Boolean {
        val bin = File(rootfs, "usr/local/bin")
        return required.all { File(bin, it).isFile && File(bin, it).canExecute() }
    }
}
