package dev.ddlinux.app.runtime

import android.content.Context
import android.os.Build
import java.io.File

enum class RuntimeState {
    UNSUPPORTED_ABI,
    ENGINE_MISSING,
    ROOTFS_MISSING,
    ROOTFS_INCOMPLETE,
    READY
}

data class RuntimeReport(
    val state: RuntimeState,
    val architecture: String,
    val enginePath: String?,
    val rootfsPath: String,
    val detail: String
) {
    val canStart: Boolean get() = state == RuntimeState.READY
}

/**
 * Read-only runtime inspection. It never downloads or executes guest code.
 * The native engine and root filesystem are provisioned in separate, verified steps.
 */
class LinuxRuntime(private val context: Context) {
    fun inspect(): RuntimeReport {
        val architecture = Build.SUPPORTED_ABIS.firstOrNull().orEmpty()
        val rootfs = File(context.filesDir, "linux/rootfs")
        val engine = File(context.applicationInfo.nativeLibraryDir, "libproot.so")

        if (Build.SUPPORTED_ABIS.none { it == "arm64-v8a" }) {
            return report(RuntimeState.UNSUPPORTED_ABI, architecture, null, rootfs,
                "Esta primeira versão do runtime exige Android ARM64 (arm64-v8a).")
        }
        if (!engine.isFile) {
            return report(RuntimeState.ENGINE_MISSING, architecture, engine, rootfs,
                "O motor PRoot ARM64 ainda não foi integrado ao APK.")
        }
        if (!rootfs.isDirectory) {
            return report(RuntimeState.ROOTFS_MISSING, architecture, engine, rootfs,
                "A distribuição Linux ainda não foi instalada.")
        }
        val release = File(rootfs, "etc/os-release")
        val shell = File(rootfs, "bin/sh")
        if (!release.isFile || !shell.exists()) {
            return report(RuntimeState.ROOTFS_INCOMPLETE, architecture, engine, rootfs,
                "A imagem Linux está incompleta: faltam /etc/os-release ou /bin/sh.")
        }
        return report(RuntimeState.READY, architecture, engine, rootfs,
            "Motor e sistema de arquivos encontrados. A validação de execução ainda é necessária.")
    }

    private fun report(
        state: RuntimeState,
        architecture: String,
        engine: File?,
        rootfs: File,
        detail: String
    ) = RuntimeReport(state, architecture, engine?.absolutePath, rootfs.absolutePath, detail)
}
