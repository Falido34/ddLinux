package dev.ddlinux.app.runtime

import android.content.Context
import java.io.File
import kotlin.concurrent.thread
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Long-lived PRoot process for the KDE desktop session. */
class LinuxDesktopSession(private val context: Context) {
    suspend fun start(runtimeDirectory: File): Process = withContext(Dispatchers.IO) {
        val nativeDir = File(context.applicationInfo.nativeLibraryDir)
        val engine = File(nativeDir, "libproot.so")
        val loader = File(nativeDir, "libproot-loader.so")
        val rootfs = File(context.filesDir, "linux/rootfs")
        if (!engine.canExecute() || !loader.canExecute()) {
            throw IllegalStateException("Motor PRoot/loader não está disponível")
        }
        if (!rootfs.isDirectory) {
            throw IllegalStateException("Rootfs Linux não encontrado. Instale o runtime antes de iniciar o desktop.")
        }
        // Repair the DroidDeck session layer on every launch. The KDE package
        // and this runtime integration are separate deliverables.
        try {
            val installed = DroidDeckIntegrationInstaller.install(context, rootfs)
            RuntimeLog.write(context, "INFO", "Integração DroidDeck verificada/reparada: ${installed.size} arquivos.")
        } catch (error: Exception) {
            RuntimeLog.write(context, "ERROR", "Não foi possível instalar a camada de integração DroidDeck.", error)
            throw IllegalStateException("Integração DroidDeck incompleta: ${error.message}", error)
        }
        if (!DroidDeckIntegrationInstaller.isInstalled(rootfs)) {
            throw IllegalStateException("Ferramentas de sessão DroidDeck ausentes. Execute novamente a instalação do desktop.")
        }
        if (!runtimeDirectory.isDirectory && !runtimeDirectory.mkdirs()) {
            throw IllegalStateException("Não foi possível preparar o socket Wayland")
        }
        val guestRuntime = File(rootfs, "run/user/0")
        if (!guestRuntime.exists() && !guestRuntime.mkdirs()) {
            throw IllegalStateException("Não foi possível preparar /run/user/0 no rootfs")
        }
        runtimeDirectory.setReadable(true, true)
        runtimeDirectory.setWritable(true, true)
        runtimeDirectory.setExecutable(true, true)

        val temp = File(context.filesDir, "linux/proot-tmp")
        if (!temp.exists() && !temp.mkdirs()) throw IllegalStateException("Não foi possível criar temporários PRoot")
        val builder = ProcessBuilder(HostExecutable.command(
            engine.absolutePath,
            "-r", rootfs.absolutePath,
            "-b", runtimeDirectory.absolutePath + ":/run/user/0",
            "-w", "/root",
            "/bin/sh", "-lc", "exec /usr/local/bin/droiddeck-desktop"
        )).redirectErrorStream(true)
        builder.environment().apply {
            put("PROOT_LOADER", loader.absolutePath)
            put("PROOT_TMP_DIR", temp.absolutePath)
            put("TMPDIR", temp.absolutePath)
            put("HOME", "/root")
            put("USER", "root")
            put("PATH", "/usr/local/sbin:/usr/local/bin:/usr/bin:/usr/sbin:/bin:/sbin")
            put("TERM", "xterm-256color")
            put("LANG", "C.UTF-8")
            put("XDG_RUNTIME_DIR", "/run/user/0")
            put("WAYLAND_DISPLAY", "wayland-0")
            put("QT_QPA_PLATFORM", "wayland")
            put("GDK_BACKEND", "wayland")
            put("DD_DEBUG_DIR", "/root/.cache/ddlinux")
            val importedLinuxDriver = GraphicsDriverManager.status(context).takeIf { it.linuxInstalled }?.linuxIcd
            if (!importedLinuxDriver.isNullOrBlank()) {
                put("DD_VK_DRIVER", "/opt/ddlinux-turnip/$importedLinuxDriver")
            }
            val loader32 = File(nativeDir, "libproot-loader32.so")
            if (loader32.isFile) put("PROOT_LOADER_32", loader32.absolutePath)
        }
        val process = builder.start()
        thread(name = "ddlinux-desktop-log", isDaemon = true) {
            runCatching {
                process.inputStream.bufferedReader().useLines { lines ->
                    lines.forEach { RuntimeLog.write(context, "DESKTOP", it) }
                }
            }.onFailure { RuntimeLog.write(context, "WARN", "Falha lendo log do desktop: ${it.message}") }
        }
        RuntimeLog.write(context, "INFO", "Sessão KDE iniciada pelo PRoot; WAYLAND_DISPLAY=wayland-0")
        process
    }
}