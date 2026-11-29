package dev.ddlinux.app.runtime

import android.content.Context
import java.io.File
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Executes user-requested commands inside the installed Arch ARM64 rootfs.
 * Each command is isolated in a fresh PRoot process; the rootfs itself is preserved.
 */
class LinuxSessionManager(private val context: Context) {
    suspend fun runCommand(command: String, timeoutSeconds: Long = 60): RuntimeProbeResult =
        withContext(Dispatchers.IO) {
            val nativeDir = File(context.applicationInfo.nativeLibraryDir)
            val engine = File(nativeDir, "libproot.so")
            val loader = File(nativeDir, "libproot-loader.so")
            val rootfs = File(context.filesDir, "linux/rootfs")
            if (!engine.canExecute() || !loader.canExecute() || !File(rootfs, "bin/sh").exists()) {
                return@withContext RuntimeProbeResult(false,
                    "Runtime incompleto: instale o Linux e valide o motor PRoot primeiro.", null)
            }

            val temp = File(context.filesDir, "linux/proot-tmp")
            if (!temp.exists() && !temp.mkdirs()) {
                return@withContext RuntimeProbeResult(false, "Não foi possível criar a área temporária do PRoot.", null)
            }

            try {
                val guestPath = "/usr/local/sbin:/usr/local/bin:/usr/bin:/usr/sbin:/bin:/sbin"
                val processBuilder = ProcessBuilder(HostExecutable.command(
                    engine.absolutePath,
                    "-r", rootfs.absolutePath,
                    "-w", "/root",
                    "/bin/sh", "-lc", command
                )).redirectErrorStream(true)
                processBuilder.environment().apply {
                    put("PROOT_LOADER", loader.absolutePath)
                    put("PROOT_TMP_DIR", temp.absolutePath)
                    put("TMPDIR", temp.absolutePath)
                    put("PATH", guestPath)
                    put("HOME", "/root")
                    put("TERM", "xterm-256color")
                    put("LANG", "C.UTF-8")
                    val loader32 = File(nativeDir, "libproot-loader32.so")
                    if (loader32.isFile) put("PROOT_LOADER_32", loader32.absolutePath)
                }
                val process = processBuilder.start()
                val output = StringBuilder()
                val reader = thread(name = "ddlinux-command-output") {
                    process.inputStream.bufferedReader().use { reader ->
                        val buffer = CharArray(4096)
                        while (true) {
                            val count = reader.read(buffer)
                            if (count < 0) break
                            synchronized(output) { output.append(buffer, 0, count) }
                        }
                    }
                }
                if (!process.waitFor(timeoutSeconds, TimeUnit.SECONDS)) {
                    process.destroy()
                    if (!process.waitFor(2, TimeUnit.SECONDS)) process.destroyForcibly()
                    reader.join(2000)
                    val text = synchronized(output) { output.toString() }
                    return@withContext RuntimeProbeResult(false,
                        (text + "\n[ddLinux] Comando interrompido após ${timeoutSeconds}s.").trim(), null)
                }
                reader.join(3000)
                val text = synchronized(output) { output.toString() }.trim()
                val exit = process.exitValue()
                RuntimeProbeResult(exit == 0, text.ifBlank { "(sem saída)" }, exit)
            } catch (error: Exception) {
                RuntimeProbeResult(false,
                    "${error.javaClass.simpleName}: ${error.message ?: "falha ao iniciar comando Linux"}", null)
            }
        }
}