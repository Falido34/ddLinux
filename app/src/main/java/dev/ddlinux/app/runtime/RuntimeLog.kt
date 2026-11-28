package dev.ddlinux.app.runtime

import android.content.Context
import android.os.Build
import java.io.File
import java.io.PrintWriter
import java.io.StringWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object RuntimeLog {
    private const val FILE_NAME = "ddlinux-diagnostic.log"
    private val lock = Any()

    fun write(context: Context, level: String, message: String, error: Throwable? = null) {
        synchronized(lock) {
            runCatching {
                val file = File(context.filesDir, "logs/$FILE_NAME")
                file.parentFile?.mkdirs()
                val timestamp = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(Date())
                file.appendText(buildString {
                    append(timestamp).append(" [").append(level).append("] ").append(message).append('\n')
                    if (error != null) {
                        append(error.javaClass.name).append(": ").append(error.message ?: "(sem mensagem)").append('\n')
                        val trace = StringWriter()
                        error.printStackTrace(PrintWriter(trace))
                        append(trace.toString()).append('\n')
                    }
                })
            }
        }
    }

    fun read(context: Context): String {
        val file = File(context.filesDir, "logs/$FILE_NAME")
        val header = buildString {
            appendLine("ddLinux diagnostic log")
            appendLine("Android: ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})")
            appendLine("Device: ${Build.MANUFACTURER} ${Build.MODEL}")
            appendLine("ABI: ${Build.SUPPORTED_ABIS.joinToString()}")
            appendLine("========================================")
        }
        return header + if (file.exists()) file.readText() else "Nenhum erro ou evento registrado ainda.\n"
    }

    fun clear(context: Context) {
        synchronized(lock) {
            File(context.filesDir, "logs/$FILE_NAME").delete()
        }
        write(context, "INFO", "Log limpo pelo usuário.")
    }
}
