package dev.ddlinux.app.runtime

import android.content.Context
import android.view.Surface
import android.util.Log
import com.droiddeck.launcher.wayland.WaylandCompositor
import java.io.File
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.delay

/**
 * Owns the Android Surface -> DroidDeck Wayland compositor -> PRoot KDE chain.
 * The native compositor is process-scoped; only the Linux desktop process is restarted.
 */
class WaylandDesktopController(private val context: Context) {
    private val compositorStarted = AtomicBoolean(false)
    private val desktopSession = LinuxDesktopSession(context)
    private val runtimeDirectory = File(context.filesDir, "wayland-runtime")
    @Volatile private var process: Process? = null
    private val firstFrameListener = Runnable { RuntimeLog.write(context, "INFO", "Primeiro quadro Wayland apresentado na tela Android.") }

    suspend fun start(surface: Surface): String {
        WaylandCompositor.setFirstFrameListener(firstFrameListener)
        if (process?.isAlive == true) {
            WaylandCompositor.nativeSetSurface(surface)
            return "Desktop KDE já está em execução."
        }
        if (!runtimeDirectory.exists() && !runtimeDirectory.mkdirs()) {
            throw IllegalStateException("Não foi possível criar o diretório Wayland")
        }
        runtimeDirectory.setReadable(true, true)
        runtimeDirectory.setWritable(true, true)
        runtimeDirectory.setExecutable(true, true)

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
                RuntimeLog.write(context, "INFO", "Compositor DroidDeck iniciado. Driver de tela: ${driver.description}")
            } catch (t: Throwable) {
                compositorStarted.set(false)
                RuntimeLog.write(context, "ERROR", "Falha ao iniciar compositor Wayland nativo.", t)
                throw IllegalStateException("Não foi possível iniciar o compositor gráfico: ${t.message}", t)
            }
        } else {
            WaylandCompositor.nativeSetSurface(surface)
        }

        val socket = File(runtimeDirectory, "wayland-0")
        var attempts = 0
        while (!socket.exists() && attempts < 100) {
            delay(100)
            attempts++
        }
        if (!socket.exists()) {
            val fault = runCatching { WaylandCompositor.compositorFault() }.getOrDefault("")
            RuntimeLog.write(context, "ERROR", "Socket Wayland não foi criado. ${fault}")
            throw IllegalStateException("O compositor não criou o socket Wayland. ${fault.ifBlank { "Verifique o log de diagnóstico." }}")
        }

        val started = desktopSession.start(runtimeDirectory)
        process = started
        Log.i("ddLinuxDesktop", "KDE PRoot process started")
        return "Sessão KDE iniciada. Aguardando o primeiro quadro."
    }

    fun sendTouch(action: Int, pointerId: Int, x: Int, y: Int) {
        if (compositorStarted.get()) runCatching { WaylandCompositor.nativeSendTouch(action, pointerId, x, y) }
    }

    fun updateSurface(surface: Surface) {
        if (compositorStarted.get()) runCatching { WaylandCompositor.nativeSetSurface(surface) }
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
