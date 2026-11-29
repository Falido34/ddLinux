package dev.ddlinux.app.runtime

import android.content.Context
import android.os.Build
import java.io.File
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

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

data class RuntimeProbeResult(
    val success: Boolean,
    val output: String,
    val exitCode: Int?
)

/**
 * Inspects the private runtime and provides an explicit, bounded executable smoke test.
 * The probe only asks PRoot for its version; it does not execute guest or downloaded code.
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
                "O runtime Linux ARM64 do DroidDeck ainda não foi instalado.")
        }
        val release = File(rootfs, "etc/os-release")
        val shell = File(rootfs, "bin/sh")
        if (!release.isFile || !shell.exists()) {
            return report(RuntimeState.ROOTFS_INCOMPLETE, architecture, engine, rootfs,
                "A imagem do runtime DroidDeck está incompleta: faltam /etc/os-release ou /bin/sh.")
        }
        return report(RuntimeState.READY, architecture, engine, rootfs,
            "Arquivos mínimos encontrados. A execução real ainda precisa ser validada.")
    }

    suspend fun testEngine(): RuntimeProbeResult = withContext(Dispatchers.IO) {
        val nativeDir = File(context.applicationInfo.nativeLibraryDir)
        val engine = File(nativeDir, "libproot.so")
        val loader = File(nativeDir, "libproot-loader.so")
        if (!engine.isFile || !engine.canExecute()) {
            return@withContext RuntimeProbeResult(false, "Executável PRoot ausente ou sem permissão.", null)
        }
        if (!loader.isFile || !loader.canExecute()) {
            return@withContext RuntimeProbeResult(false, "Loader PRoot ausente ou sem permissão.", null)
        }

        try {
            val process = ProcessBuilder(HostExecutable.command(engine.absolutePath, "--version"))
                .redirectErrorStream(true)
            process.environment()["PROOT_LOADER"] = loader.absolutePath
            val loader32 = File(nativeDir, "libproot-loader32.so")
            if (loader32.isFile) process.environment()["PROOT_LOADER_32"] = loader32.absolutePath

            val child = process.start()
            if (!child.waitFor(8, TimeUnit.SECONDS)) {
                child.destroyForcibly()
                return@withContext RuntimeProbeResult(false, "Tempo limite excedido ao iniciar o PRoot (8 s).", null)
            }
            val output = child.inputStream.bufferedReader().use { it.readText() }.trim()
            val exit = child.exitValue()
            RuntimeProbeResult(exit == 0, output.ifBlank { "PRoot terminou sem apresentar saída." }, exit)
        } catch (error: Exception) {
            RuntimeProbeResult(false, "${error.javaClass.simpleName}: ${error.message ?: "falha ao iniciar o processo"}", null)
        }
    }

    suspend fun testLinuxShell(): RuntimeProbeResult = withContext(Dispatchers.IO) {
        val nativeDir = File(context.applicationInfo.nativeLibraryDir)
        val engine = File(nativeDir, "libproot.so")
        val loader = File(nativeDir, "libproot-loader.so")
        val rootfs = File(context.filesDir, "linux/rootfs")
        if (!engine.canExecute() || !loader.canExecute() || !File(rootfs, "bin/sh").exists()) {
            return@withContext RuntimeProbeResult(false, "Motor, loader ou /bin/sh não está disponível.", null)
        }
        try {
            // PRoot needs a writable host-side temp directory for its
            // filesystem probe/glue files. Keep it inside ddLinux private storage.
            val prootTmp = File(context.filesDir, "linux/proot-tmp")
            if (!prootTmp.exists() && !prootTmp.mkdirs()) {
                return@withContext RuntimeProbeResult(false,
                    "Não foi possível criar o diretório temporário privado do PRoot: ${prootTmp.absolutePath}", null)
            }
            val guestPath = "/usr/local/sbin:/usr/local/bin:/usr/bin:/usr/sbin:/bin:/sbin"
            val child = ProcessBuilder(
                HostExecutable.command(engine.absolutePath, "-r", rootfs.absolutePath, "-w", "/",
                "/bin/sh", "-c",
                "export PATH='$guestPath'; " +
                    "echo DDLINUX_ROOTFS_OK; " +
                    "echo PATH=\$PATH; " +
                    "for cmd in uname id cat; do command -v \$cmd || true; done; " +
                    "uname -m; id; cat /etc/os-release"
                )
            ).redirectErrorStream(true).apply {
                environment()["PROOT_LOADER"] = loader.absolutePath
                environment()["PROOT_TMP_DIR"] = prootTmp.absolutePath
                environment()["TMPDIR"] = prootTmp.absolutePath
                environment()["PATH"] = guestPath
                environment()["HOME"] = "/root"
                val loader32 = File(nativeDir, "libproot-loader32.so")
                if (loader32.isFile) environment()["PROOT_LOADER_32"] = loader32.absolutePath
            }.start()
            if (!child.waitFor(20, TimeUnit.SECONDS)) {
                child.destroyForcibly()
                return@withContext RuntimeProbeResult(false, "Tempo limite excedido ao executar o shell Linux (20 s).", null)
            }
            val output = child.inputStream.bufferedReader().use { it.readText() }.trim()
            val exit = child.exitValue()
            RuntimeProbeResult(exit == 0 && output.contains("DDLINUX_ROOTFS_OK"),
                output.ifBlank { "O shell Linux não retornou saída." }, exit)
        } catch (error: Exception) {
            RuntimeProbeResult(false, "${error.javaClass.simpleName}: ${error.message ?: "falha ao executar shell Linux"}", null)
        }
    }

    private fun report(
        state: RuntimeState,
        architecture: String,
        engine: File?,
        rootfs: File,
        detail: String
    ) = RuntimeReport(state, architecture, engine?.absolutePath, rootfs.absolutePath, detail)
}