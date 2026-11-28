package dev.ddlinux.app.runtime

import android.content.Context
import android.os.Build
import java.io.File

enum class RuntimeState {
    UNSUPPORTED_ABI,
    ENGINE_MISSING,
    LOADER_MISSING,
    ENGINE_NOT_EXECUTABLE,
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
    // READY only means that the expected files exist; it is not an execution test.
    val canStart: Boolean get() = state == RuntimeState.READY
}

/**
 * Read-only runtime inspection. It never downloads or executes guest code.
 * The native engine and root filesystem are provisioned in separate, verified steps.
 */
class LinuxRuntime(private val context: Context) {
    fun inspect(): RuntimeReport {
        val supportedArm64 = Build.SUPPORTED_ABIS.firstOrNull { it == "arm64-v8a" }
        val architecture = supportedArm64 ?: Build.SUPPORTED_ABIS.firstOrNull().orEmpty()
        val rootfs = File(context.filesDir, "linux/rootfs")
        val engine = File(context.applicationInfo.nativeLibraryDir, "libproot.so")

        if (supportedArm64 == null) {
            return report(RuntimeState.UNSUPPORTED_ABI, architecture, null, rootfs,
                "Esta primeira versão do runtime exige Android ARM64 (arm64-v8a).")
        }
        if (!engine.isFile) {
            return report(RuntimeState.ENGINE_MISSING, architecture, engine, rootfs,
                "O motor PRoot ARM64 ainda não foi integrado ao APK.")
        }
        val loader = File(context.applicationInfo.nativeLibraryDir, "libproot-loader.so")
        if (!loader.isFile) {
            return report(RuntimeState.LOADER_MISSING, architecture, engine, rootfs,
                "O loader ELF do PRoot não foi empacotado no APK.")
        }
        if (!loader.canExecute()) {
            return report(RuntimeState.ENGINE_NOT_EXECUTABLE, architecture, engine, rootfs,
                "O loader ELF existe, mas o Android não permite executá-lo.")
        }
        if (!engine.canExecute()) {
            return report(RuntimeState.ENGINE_NOT_EXECUTABLE, architecture, engine, rootfs,
                "O arquivo do motor existe, mas o Android não permite executá-lo.")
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
            "Arquivos mínimos encontrados. A execução real ainda precisa ser validada.")
    }

    private fun report(
        state: RuntimeState,
        architecture: String,
        engine: File?,
        rootfs: File,
        detail: String
    ) = RuntimeReport(state, architecture, engine?.absolutePath, rootfs.absolutePath, detail)
}
