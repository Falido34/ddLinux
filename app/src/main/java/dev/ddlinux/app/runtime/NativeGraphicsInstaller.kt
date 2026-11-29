package dev.ddlinux.app.runtime

import android.content.Context
import android.os.Build
import android.system.Os
import android.util.Log
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream
import org.apache.commons.compress.compressors.zstandard.ZstdCompressorInputStream
import org.json.JSONObject
import java.io.BufferedInputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

/** Android-side display driver installer. Linux Mesa/Freedreno is a separate driver. */
object NativeGraphicsInstaller {
    private const val TAG = "ddLinuxGraphics"
    private const val DRIVER_ID = "turnip-sdk36"
    private const val ASSET = "graphics_driver/adrenotools-turnip-sdk36.tzst"

    data class DisplayDriver(val path: String?, val libraryName: String?, val description: String)

    fun prepare(context: Context): DisplayDriver {
        val soc = Build.SOC_MODEL.orEmpty()
        val model = Build.MODEL.orEmpty()
        val adreno8xx = soc.contains("SM8735", ignoreCase = true) ||
            model.contains("25053PC47G", ignoreCase = true) ||
            model.contains("POCO F7", ignoreCase = true)
        val imported = GraphicsDriverManager.androidDriver(context)
        if (imported != null) {
            Log.i(TAG, "Usando Turnip Android importado pelo usuário: ${imported.second}")
            return DisplayDriver(imported.first, imported.second, "Turnip Android importado")
        }
        val kgsl = File("/dev/kgsl-3d0").exists() || File("/sys/class/kgsl/kgsl-3d0").exists()
        if (!adreno8xx || !kgsl) {
            val reason = if (!adreno8xx) "GPU fora do perfil Adreno 8xx" else "KGSL não acessível; usando Vulkan do Android"
            Log.w(TAG, reason)
            return DisplayDriver(null, null, reason)
        }

        val base = File(context.filesDir, "graphics_driver")
        val target = File(base, DRIVER_ID)
        val meta = File(target, "meta.json")
        if (!meta.isFile()) {
            if (!base.exists() && !base.mkdirs()) throw IOException("Não foi possível criar diretório de drivers")
            val staging = File(base, ".$DRIVER_ID-${System.nanoTime()}.staging")
            deleteTree(staging)
            if (!staging.mkdirs()) throw IOException("Não foi possível criar diretório temporário do Turnip")
            try {
                context.assets.open(ASSET).use { source ->
                    ZstdCompressorInputStream(BufferedInputStream(source, 65536)).use { zstd ->
                        TarArchiveInputStream(zstd).use { tar ->
                            while (true) {
                                val entry = tar.nextTarEntry ?: break
                                val output = File(staging, entry.name).canonicalFile
                                val root = staging.canonicalFile
                                if (output != root && !output.path.startsWith(root.path + File.separator)) {
                                    throw IOException("Entrada inválida no pacote Turnip: ${entry.name}")
                                }
                                if (entry.isDirectory) {
                                    if (!output.exists() && !output.mkdirs()) throw IOException("Falha ao criar diretório do Turnip")
                                } else if (entry.isSymbolicLink) {
                                    val targetPath = File(output.parentFile, entry.linkName).canonicalFile
                                    if (targetPath != root && !targetPath.path.startsWith(root.path + File.separator)) {
                                        throw IOException("Link simbólico inválido no pacote Turnip")
                                    }
                                    output.parentFile?.mkdirs()
                                    if (output.exists() || java.nio.file.Files.isSymbolicLink(output.toPath())) output.delete()
                                    Os.symlink(entry.linkName, output.absolutePath)
                                } else if (entry.isFile) {
                                    output.parentFile?.mkdirs()
                                    FileOutputStream(output).use { sink -> tar.copyTo(sink) }
                                    if ((entry.mode and 0b001001001) != 0) output.setExecutable(true, false)
                                }
                            }
                        }
                    }
                }
                val stagedMeta = File(staging, "meta.json")
                if (!stagedMeta.isFile()) throw IOException("Pacote Turnip sem meta.json")
                val parsed = JSONObject(stagedMeta.readText())
                val lib = parsed.optString("libraryName")
                if (lib.isBlank() || !File(staging, lib).isFile()) throw IOException("Biblioteca Turnip não encontrada: $lib")
                if (target.exists()) deleteTree(target)
                if (!staging.renameTo(target)) throw IOException("Não foi possível ativar o driver Turnip")
            } catch (t: Throwable) {
                deleteTree(staging)
                throw t
            }
        }

        val metadata = JSONObject(meta.readText())
        val library = metadata.optString("libraryName")
        if (library.isBlank() || !File(target, library).isFile()) throw IOException("Driver Turnip instalado está incompleto")
        Log.i(TAG, "Turnip Android selecionado: $DRIVER_ID / $library")
        return DisplayDriver(target.absolutePath + File.separator, library, "Turnip Android $DRIVER_ID")
    }

    private fun deleteTree(file: File) {
        if (!file.exists() && !java.nio.file.Files.isSymbolicLink(file.toPath())) return
        if (file.isDirectory && !java.nio.file.Files.isSymbolicLink(file.toPath())) file.listFiles()?.forEach(::deleteTree)
        file.delete()
    }
}