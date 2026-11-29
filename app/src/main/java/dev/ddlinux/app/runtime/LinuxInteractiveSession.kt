package dev.ddlinux.app.runtime

import android.content.Context
import java.io.BufferedWriter
import java.io.File
import java.io.OutputStreamWriter
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.concurrent.thread
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Long-lived interactive shell in the installed rootfs.
 * Unlike runCommand(), this keeps shell state (cwd and exported variables) between commands.
 */
class LinuxInteractiveSession(private val context: Context) {
    private val lock = Any()
    private val closed = AtomicBoolean(true)
    private var process: Process? = null
    private var input: BufferedWriter? = null

    suspend fun start(
        onOutput: (String) -> Unit,
        onExit: (Int?) -> Unit
    ): Boolean = withContext(Dispatchers.IO) {
        synchronized(lock) {
            if (process?.isAlive == true) return@withContext true
            val nativeDir = File(context.applicationInfo.nativeLibraryDir)
            val engine = File(nativeDir, "libproot.so")
            val loader = File(nativeDir, "libproot-loader.so")
            val rootfs = File(context.filesDir, "linux/rootfs")
            if (!engine.canExecute() || !loader.canExecute() || !File(rootfs, "bin/sh").isFile) {
                onOutput("Runtime incompleto: instale e valide o Arch Linux ARM64 primeiro.\n")
                return@withContext false
            }
            val temp = File(context.filesDir, "linux/proot-tmp")
            if (!temp.exists() && !temp.mkdirs()) {
                onOutput("Não foi possível criar a área temporária do PRoot.\n")
                return@withContext false
            }
            try {
                val builder = ProcessBuilder(HostExecutable.command(
                    engine.absolutePath, "-r", rootfs.absolutePath, "-w", "/root",
                    "/bin/sh"
                )).redirectErrorStream(true)
                builder.environment().apply {
                    put("PROOT_LOADER", loader.absolutePath)
                    put("PROOT_TMP_DIR", temp.absolutePath)
                    put("TMPDIR", temp.absolutePath)
                    put("PATH", "/usr/local/sbin:/usr/local/bin:/usr/bin:/usr/sbin:/bin:/sbin")
                    put("HOME", "/root")
                    put("TERM", "xterm-256color")
                    put("LANG", "C.UTF-8")
                    val loader32 = File(nativeDir, "libproot-loader32.so")
                    if (loader32.isFile) put("PROOT_LOADER_32", loader32.absolutePath)
                }
                val child = builder.start()
                process = child
                input = BufferedWriter(OutputStreamWriter(child.outputStream))
                closed.set(false)
                onOutput("Sessão interativa iniciada em /root (Arch Linux ARM64).\n")
                thread(name = "ddlinux-interactive-output", isDaemon = true) {
                    try {
                        child.inputStream.bufferedReader().use { reader ->
                            val buffer = CharArray(2048)
                            while (!closed.get()) {
                                val count = reader.read(buffer)
                                if (count < 0) break
                                if (count > 0) onOutput(String(buffer, 0, count))
                            }
                        }
                    } catch (error: Exception) {
                        if (!closed.get()) onOutput("\n[Leitura do terminal: ${error.message}]\n")
                    } finally {
                        val code = try { child.waitFor() } catch (_: Exception) { null }
                        closed.set(true)
                        synchronized(lock) {
                            if (process === child) {
                                process = null
                                input = null
                            }
                        }
                        onExit(code)
                    }
                }
                true
            } catch (error: Exception) {
                onOutput("Falha ao iniciar sessão: ${error.javaClass.simpleName}: ${error.message}\n")
                false
            }
        }
    }

    fun send(command: String): Boolean = synchronized(lock) {
        val writer = input ?: return false
        if (closed.get() || process?.isAlive != true) return false
        return try {
            writer.write(command)
            writer.newLine()
            writer.flush()
            true
        } catch (_: Exception) { false }
    }

    fun stop() {
        val child = synchronized(lock) {
            closed.set(true)
            try { input?.close() } catch (_: Exception) {}
            input = null
            process.also { process = null }
        }
        child?.destroy()
        if (child?.isAlive == true) child.destroyForcibly()
    }

    fun isRunning(): Boolean = synchronized(lock) { !closed.get() && process?.isAlive == true }
}