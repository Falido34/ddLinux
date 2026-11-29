package dev.ddlinux.app.runtime

import android.content.Context
import android.system.Os
import android.util.Log
import android.view.Surface
import com.droiddeck.launcher.wayland.WaylandCompositor
import java.io.File
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.delay

/**
 * Owns Android Surface -> native DroidDeck compositor -> PRoot KDE.
 * The output size and native session log must be configured before nativeStart:
 * otherwise the compositor can create a Wayland socket while having no usable output.
 */
class WaylandDesktopController(private val context: Context) {
    private val compositorStarted = AtomicBoolean(false)
    private val desktopSession = LinuxDesktopSession(context)
    private val runtimeDirectory = File(context.filesDir, "wayland-runtime")
    private val nativeLog = File(runtimeDirectory, "wayland.log")
    @Volatile private var process: Process? = null
    @Volatile var onStatus: ((String) -> Unit)? = null
    @Volatile private var firstFrameReceived = false

    private val firstFrameListener = Runnable {
        firstFrameReceived = true
        RuntimeLog.write(context, "INFO", "Primeiro quadro Wayland apresentado na tela Android.")
        onStatus?.invoke("Desktop KDE exibido com sucesso.")
    }

    suspend fun start(surface: Surface, width: Int, height: Int): String {
        require(surface.isValid) { "A superfície Android não está válida." }
        require(width > 0 && height > 0) { "Dimensões inválidas da tela: ${width}x${height}." }
        WaylandCompositor.setFirstFrameListener(firstFrameListener)

        if (!runtimeDirectory.exists() && !runtimeDirectory.mkdirs()) {
            throw IllegalStateException("Não foi possível criar o diretório Wayland")
        }
        runtimeDirectory.setReadable(true, true)
        runtimeDirectory.setWritable(true, true)
        runtimeDirectory.setExecutable(true, true)

        if (process?.isAlive == true) {
            WaylandCompositor.nativeSetSurface(surface)
            if (!WaylandCompositor.nativeWaitSurface(5000)) {
                throw IllegalStateException("O compositor não aplicou a nova superfície Android.")
            }
            WaylandCompositor.nativeResizeOutput(width, height)
            return "Sessão KDE ativa. Saída atualizada para ${width}x${height}; aguardando quadro."
        }

        // Native compositor reads DD_WAYLAND_LOG with getenv() during startup.
        // Android's Os.setenv is process-wide and must run before nativeStart.
        runCatching { nativeLog.delete() }
        runCatching { File(context.filesDir, "logs/wayland-log-offset").delete() }
        runCatching { File(context.filesDir, "logs/desktop-log-offset").delete() }
        WaylandCompositor.setSessionLogFile(nativeLog)
        try {
            Os.setenv("DD_WAYLAND_LOG", nativeLog.absolutePath, true)
        } catch (t: Throwable) {
            RuntimeLog.write(context, "WARN", "Não foi possível configurar DD_WAYLAND_LOG: ${t.message}")
        }

        firstFrameReceived = false
        WaylandCompositor.nativeResetFirstFrame()
        // Configure the initial Android output before the compositor thread starts.
        // nativeResizeOutput() is retained after startup to notify the Wayland output.
        WaylandCompositor.nativeSetOutputSize(width, height)
        if (compositorStarted.compareAndSet(false, true)) {
            try {
                val driver = NativeGraphicsInstaller.prepare(context)
                WaylandCompositor.nativeStartWithSurface(
                    surface,
                    runtimeDirectory.absolutePath,
                    driver.path,
                    driver.libraryName,
                    context.applicationInfo.nativeLibraryDir,
                    true
                )
                if (!WaylandCompositor.nativeWaitSurface(5000)) {
                    throw IllegalStateException("O compositor nativo não confirmou a superfície Android em 5 segundos.")
                }
                WaylandCompositor.nativeResizeOutput(width, height)
                RuntimeLog.write(context, "INFO", "Compositor DroidDeck iniciado. Driver: ${driver.description}; saída: ${width}x${height}; log nativo: ${nativeLog.absolutePath}")
            } catch (t: Throwable) {
                compositorStarted.set(false)
                RuntimeLog.write(context, "ERROR", "Falha ao iniciar compositor Wayland nativo.", t)
                throw IllegalStateException("Não foi possível iniciar o compositor gráfico: ${t.message}", t)
            }
        } else {
            WaylandCompositor.nativeSetSurface(surface)
            if (!WaylandCompositor.nativeWaitSurface(5000)) {
                throw IllegalStateException("O compositor não confirmou a superfície Android.")
            }
            WaylandCompositor.nativeResizeOutput(width, height)
        }

        val socket = File(runtimeDirectory, "wayland-0")
        var attempts = 0
        while (!socket.exists() && attempts < 100) {
            delay(100)
            attempts++
        }
        if (!socket.exists()) {
            val fault = runCatching { WaylandCompositor.compositorFault() }.getOrDefault("")
            appendNativeLog()
            RuntimeLog.write(context, "ERROR", "Socket Wayland não foi criado. ${fault}")
            throw IllegalStateException("O compositor não criou o socket Wayland. ${fault.ifBlank { "Consulte o diagnóstico." }}")
        }

        val started = desktopSession.start(runtimeDirectory)
        process = started
        Log.i("ddLinuxDesktop", "KDE PRoot process started")
        RuntimeLog.write(context, "INFO", "KDE iniciado; aguardando primeiro quadro. Driver de tela: ${WaylandCompositor.displayDriver()}")
        monitorSession(started)
        return "Sessão KDE iniciada. Verificando a apresentação do primeiro quadro…"
    }

    private fun monitorSession(session: Process) {
        Thread({
            val deadline = System.currentTimeMillis() + 20000
            while (session.isAlive && !firstFrameReceived && System.currentTimeMillis() < deadline) {
                try { Thread.sleep(1000) } catch (_: InterruptedException) { return@Thread }
                appendNativeLog()
                appendDesktopLog()
            }
            if (!session.isAlive) {
                RuntimeLog.write(context, "ERROR", "Processo KDE terminou com código ${runCatching { session.exitValue() }.getOrDefault(-1)}.")
                appendNativeLog()
                onStatus?.invoke("O processo KDE encerrou. Consulte o diagnóstico atualizado.")
            } else if (!firstFrameReceived) {
                val fault = runCatching { WaylandCompositor.compositorFault() }.getOrDefault("")
                val driver = runCatching { WaylandCompositor.displayDriver() }.getOrDefault("")
                RuntimeLog.write(context, "ERROR", "Nenhum quadro Wayland após 20s. Driver=$driver; falha do compositor=$fault")
                appendNativeLog()
                onStatus?.invoke("KDE continua ativo, mas não apresentou imagem. Diagnóstico atualizado.")
            }
        }, "ddlinux-session-watchdog").apply { isDaemon = true; start() }
    }

    private fun appendDesktopLog() {
        val desktopLog = File(context.filesDir, "linux/rootfs/root/.cache/ddlinux/desktop.log")
        if (!desktopLog.isFile) return
        runCatching {
            val marker = File(context.filesDir, "logs/desktop-log-offset")
            val previous = marker.takeIf { it.isFile }?.readText()?.toLongOrNull() ?: 0L
            val length = desktopLog.length()
            if (length > previous) {
                desktopLog.inputStream().use { input ->
                    input.skip(previous)
                    val bytes = input.readNBytes((length - previous).coerceAtMost(128 * 1024).toInt())
                    if (bytes.isNotEmpty()) RuntimeLog.write(context, "DESKTOP", String(bytes))
                }
                marker.parentFile?.mkdirs()
                marker.writeText(length.toString())
            }
        }.onFailure { RuntimeLog.write(context, "WARN", "Falha lendo log KDE: " + it.message) }
    }
    private fun appendNativeLog() {
        if (!nativeLog.isFile) return
        runCatching {
            val marker = File(context.filesDir, "logs/wayland-log-offset")
            val previous = marker.takeIf { it.isFile }?.readText()?.toLongOrNull() ?: 0L
            val length = nativeLog.length()
            if (length > previous) {
                nativeLog.inputStream().use { input ->
                    input.skip(previous)
                    val bytes = input.readNBytes((length - previous).coerceAtMost(256 * 1024).toInt())
                    if (bytes.isNotEmpty()) RuntimeLog.write(context, "WAYLAND", String(bytes))
                }
                marker.parentFile?.mkdirs()
                marker.writeText(length.toString())
            }
        }.onFailure { RuntimeLog.write(context, "WARN", "Falha lendo log nativo Wayland: ${it.message}") }
    }

    fun sendTouch(action: Int, pointerId: Int, x: Int, y: Int) {
        if (compositorStarted.get()) runCatching { WaylandCompositor.nativeSendTouch(action, pointerId, x, y) }
    }

    fun updateSurface(surface: Surface, width: Int, height: Int) {
        if (compositorStarted.get() && surface.isValid) runCatching {
            WaylandCompositor.nativeSetSurface(surface)
            WaylandCompositor.nativeResizeOutput(width.coerceAtLeast(1), height.coerceAtLeast(1))
        }.onFailure { RuntimeLog.write(context, "ERROR", "Falha ao redimensionar saída Wayland.", it) }
    }

    fun stop() {
        process?.let {
            if (it.isAlive) {
                it.destroy()
                if (it.isAlive) it.destroyForcibly()
            }
        }
        process = null
        WaylandCompositor.clearFirstFrameListener(firstFrameListener)
        if (compositorStarted.get()) runCatching { WaylandCompositor.nativeSetSurface(null) }
    }
}
