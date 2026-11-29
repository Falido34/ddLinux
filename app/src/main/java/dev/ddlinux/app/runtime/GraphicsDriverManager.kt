package dev.ddlinux.app.runtime

import android.content.Context
import android.net.Uri
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream
import org.apache.commons.compress.compressors.zstandard.ZstdCompressorInputStream
import org.json.JSONObject
import java.io.BufferedInputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.zip.ZipInputStream

/** Imports the Android/Bionic compositor driver and Linux/glibc Vulkan ICD independently. */
object GraphicsDriverManager {
    private const val ANDROID_DIR = "graphics_driver/android-imported"
    private const val LINUX_DIR = "linux/rootfs/opt/ddlinux-turnip"

    data class Status(val androidInstalled: Boolean, val linuxInstalled: Boolean, val linuxIcd: String?)

    fun status(context: Context): Status {
        val android = File(context.filesDir, ANDROID_DIR)
        val meta = File(android, "meta.json")
        val androidOk = meta.isFile && runCatching {
            val lib = JSONObject(meta.readText()).optString("libraryName")
            lib.isNotBlank() && File(android, lib).isFile
        }.getOrDefault(false)
        val linux = File(context.filesDir, LINUX_DIR)
        val icd = linux.walkTopDown().firstOrNull { it.isFile && it.extension.equals("json", true) && runCatching {
            val obj = JSONObject(it.readText())
            val path = obj.optJSONObject("ICD")?.optString("library_path").orEmpty()
            path.isNotBlank() && resolveLibrary(it.parentFile ?: linux, path).isFile
        }.getOrDefault(false) }
        return Status(androidOk, icd != null, icd?.relativeTo(linux)?.path)
    }

    fun import(context: Context, uri: Uri, androidDisplay: Boolean): String {
        val base = File(context.cacheDir, "driver-import-${System.nanoTime()}")
        if (!base.mkdirs()) throw IOException("Não foi possível preparar importação")
        val archive = File(base, "driver.archive")
        try {
            context.contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(archive).use { output -> input.copyTo(output) }
            } ?: throw IOException("Não foi possível abrir o arquivo selecionado")
            val staging = File(base, "unpacked").apply { mkdirs() }
            extract(archive, staging)
            val destination = File(context.filesDir, if (androidDisplay) ANDROID_DIR else LINUX_DIR)
            var packageRoot = staging
            if (androidDisplay) {
                val meta = staging.walkTopDown().firstOrNull { it.isFile && it.name == "meta.json" }
                    ?: throw IOException("Pacote Android inválido: meta.json ausente")
                packageRoot = meta.parentFile ?: staging
                val library = JSONObject(meta.readText()).optString("libraryName")
                if (library.isBlank() || !File(packageRoot, library).isFile) {
                    throw IOException("Pacote Android inválido: libraryName não encontrado")
                }
            } else {
                val validIcd = staging.walkTopDown().firstOrNull { file ->
                    file.isFile && file.extension.equals("json", true) && runCatching {
                        val path = JSONObject(file.readText()).optJSONObject("ICD")?.optString("library_path").orEmpty()
                        path.isNotBlank() && resolveLibrary(file.parentFile ?: staging, path).isFile
                    }.getOrDefault(false)
                } ?: throw IOException("Pacote Linux inválido: ICD Vulkan ou libvulkan_freedreno.so ausente")
                val libraryPath = JSONObject(validIcd.readText()).getJSONObject("ICD").getString("library_path")
                if (!resolveLibrary(validIcd.parentFile ?: staging, libraryPath).name.contains("freedreno")) {
                    throw IOException("O ICD selecionado não aponta para libvulkan_freedreno.so")
                }
            }
            val backup = File(destination.parentFile, destination.name + ".previous")
            deleteTree(backup)
            if (destination.exists() && !destination.renameTo(backup)) throw IOException("Não foi possível preservar o driver anterior")
            if (!packageRoot.renameTo(destination)) {
                if (backup.exists()) backup.renameTo(destination)
                throw IOException("Não foi possível ativar o novo driver")
            }
            deleteTree(backup)
            return if (androidDisplay) "Turnip Android importado e validado." else "Turnip Linux importado. Será usado pelo Vulkan dentro do rootfs."
        } finally {
            deleteTree(base)
        }
    }

    fun androidDriver(context: Context): Pair<String?, String?>? {
        val dir = File(context.filesDir, ANDROID_DIR)
        val meta = File(dir, "meta.json")
        if (!meta.isFile) return null
        val library = runCatching { JSONObject(meta.readText()).optString("libraryName") }.getOrNull()
        return if (!library.isNullOrBlank() && File(dir, library).isFile) dir.absolutePath + File.separator to library else null
    }

    private fun resolveLibrary(parent: File, path: String): File {
        val direct = File(path)
        return if (direct.isAbsolute) direct else File(parent, path)
    }

    private fun extract(archive: File, target: File) {
        val signature = archive.inputStream().use { input -> ByteArray(4).also { input.read(it) } }
        val isZip = signature.size >= 2 && signature[0] == 0x50.toByte() && signature[1] == 0x4b.toByte()
        if (isZip) {
            ZipInputStream(archive.inputStream().buffered()).use { zip ->
                while (true) {
                    val entry = zip.nextEntry ?: break
                    val out = safeChild(target, entry.name)
                    if (entry.isDirectory) out.mkdirs() else {
                        out.parentFile?.mkdirs()
                        FileOutputStream(out).use { zip.copyTo(it) }
                    }
                    zip.closeEntry()
                }
            }
        } else {
            FileInputStreamCompat.open(archive).use { raw ->
                ZstdCompressorInputStream(BufferedInputStream(raw, 65536)).use { zstd ->
                    TarArchiveInputStream(zstd).use { tar ->
                        while (true) {
                            val entry = tar.nextTarEntry ?: break
                            val out = safeChild(target, entry.name)
                            when {
                                entry.isDirectory -> out.mkdirs()
                                entry.isFile -> {
                                    out.parentFile?.mkdirs()
                                    FileOutputStream(out).use { tar.copyTo(it) }
                                }
                                entry.isSymbolicLink -> {
                                    val link = File(out.parentFile, entry.linkName).canonicalFile
                                    if (!link.toPath().startsWith(target.canonicalFile.toPath())) throw IOException("Link inválido no pacote")
                                    out.parentFile?.mkdirs()
                                    android.system.Os.symlink(entry.linkName, out.absolutePath)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private fun safeChild(root: File, name: String): File {
        val out = File(root, name).canonicalFile
        if (!out.toPath().startsWith(root.canonicalFile.toPath())) throw IOException("Caminho inválido no pacote: $name")
        return out
    }

    private fun deleteTree(file: File) {
        if (!file.exists()) return
        if (file.isDirectory) file.listFiles()?.forEach(::deleteTree)
        file.delete()
    }

    private object FileInputStreamCompat {
        fun open(file: File) = java.io.FileInputStream(file)
    }
}