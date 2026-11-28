package dev.ddlinux.app.runtime

import android.content.Context
import java.io.BufferedInputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.nio.file.Files
import java.nio.file.Path
import java.security.MessageDigest
import java.util.zip.GZIPInputStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream

data class RootfsInstallResult(val success: Boolean, val message: String)

class RootfsInstaller(private val context: Context) {
    companion object {
        private const val VERSION = "3.24.4"
        private const val FILE_NAME = "alpine-minirootfs-$VERSION-aarch64.tar.gz"
        private const val BASE_URL = "https://dl-cdn.alpinelinux.org/alpine/v3.24/releases/aarch64/"
        private const val MAX_ARCHIVE_BYTES = 64L * 1024 * 1024
        private const val MAX_EXPANDED_BYTES = 512L * 1024 * 1024
        private const val MAX_ENTRIES = 80000
    }

    suspend fun install(onProgress: (String) -> Unit = {}): RootfsInstallResult = withContext(Dispatchers.IO) {
        val linuxDir = File(context.filesDir, "linux")
        val archive = File(linuxDir, "alpine-rootfs.tar.gz")
        val staging = File(linuxDir, "rootfs-staging")
        val target = File(linuxDir, "rootfs")
        try {
            if (!linuxDir.exists() && !linuxDir.mkdirs()) error("Não foi possível criar o diretório Linux.")
            onProgress("Baixando checksum oficial do Alpine $VERSION…")
            val checksumText = downloadText(BASE_URL + "$FILE_NAME.sha256")
            val expected = checksumText.trim().split(Regex("\\s+")).firstOrNull()
                ?.lowercase()?.takeIf { it.matches(Regex("[0-9a-f]{64}")) }
                ?: error("O servidor não forneceu um SHA-256 válido.")
            onProgress("Baixando rootfs ARM64 (aprox. 4 MB)…")
            downloadFile(BASE_URL + FILE_NAME, archive)
            if (archive.length() !in 1..MAX_ARCHIVE_BYTES) error("Tamanho do arquivo compactado fora do limite permitido.")
            onProgress("Verificando SHA-256…")
            val actual = sha256(archive)
            if (!actual.equals(expected, ignoreCase = true)) error("SHA-256 divergente. O arquivo foi rejeitado.")
            onProgress("Extraindo distribuição com validação de caminhos…")
            if (staging.exists()) staging.deleteRecursively()
            if (!staging.mkdirs()) error("Não foi possível preparar a extração.")
            extractSafely(archive, staging)
            val release = File(staging, "etc/os-release")
            val shell = File(staging, "bin/sh")
            if (!release.isFile || !shell.exists()) error("A imagem não contém /etc/os-release e /bin/sh.")
            if (target.exists() && !target.deleteRecursively()) error("Não foi possível substituir a instalação anterior.")
            if (!staging.renameTo(target)) error("Não foi possível ativar o rootfs instalado.")
            archive.delete()
            onProgress("Alpine Linux $VERSION instalado.")
            RootfsInstallResult(true, "Alpine Linux $VERSION ARM64 instalado e verificado.")
        } catch (e: Exception) {
            staging.deleteRecursively()
            archive.delete()
            RootfsInstallResult(false, e.message ?: "Falha desconhecida ao instalar a distribuição.")
        }
    }

    private fun downloadText(address: String): String {
        val connection = URL(address).openConnection() as HttpURLConnection
        connection.connectTimeout = 15000
        connection.readTimeout = 20000
        connection.instanceFollowRedirects = true
        try {
            if (connection.responseCode != HttpURLConnection.HTTP_OK) error("HTTP ${connection.responseCode} ao obter checksum.")
            return connection.inputStream.bufferedReader(Charsets.US_ASCII).use { it.readText() }
        } finally { connection.disconnect() }
    }

    private fun downloadFile(address: String, destination: File) {
        val connection = URL(address).openConnection() as HttpURLConnection
        connection.connectTimeout = 15000
        connection.readTimeout = 30000
        connection.instanceFollowRedirects = true
        try {
            if (connection.responseCode != HttpURLConnection.HTTP_OK) error("HTTP ${connection.responseCode} ao baixar rootfs.")
            val declared = connection.contentLengthLong
            if (declared > MAX_ARCHIVE_BYTES) error("O arquivo excede o limite de download.")
            connection.inputStream.use { input ->
                FileOutputStream(destination).use { output ->
                    val buffer = ByteArray(32768)
                    var total = 0L
                    while (true) {
                        val count = input.read(buffer)
                        if (count < 0) break
                        total += count
                        if (total > MAX_ARCHIVE_BYTES) error("Download excedeu o limite de segurança.")
                        output.write(buffer, 0, count)
                    }
                    output.fd.sync()
                }
            }
        } finally { connection.disconnect() }
    }

    private fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        FileInputStream(file).use { input ->
            val buffer = ByteArray(32768)
            while (true) {
                val count = input.read(buffer)
                if (count < 0) break
                digest.update(buffer, 0, count)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    private data class PendingLink(val path: String, val target: String)

    private fun extractSafely(archive: File, destination: File) {
        val root = destination.toPath().toAbsolutePath().normalize()
        val links = linkedMapOf<String, String>()
        val pending = mutableListOf<PendingLink>()
        var expanded = 0L
        var entries = 0

        fun safeName(raw: String): String {
            val cleaned = raw.removePrefix("./").trimEnd('/')
            if (cleaned.isBlank() || cleaned.startsWith("/") || cleaned.split('/').any { it == ".." || it.isBlank() })
                error("Caminho inválido no arquivo: $raw")
            return cleaned
        }

        fun resolveVirtual(name: String): String {
            var current = name
            repeat(40) {
                val parts = current.split('/')
                var replaced = false
                for (index in parts.size downTo 1) {
                    val prefix = parts.take(index).joinToString("/")
                    val linkTarget = links[prefix] ?: continue
                    val suffix = parts.drop(index).joinToString("/")
                    current = if (suffix.isEmpty()) linkTarget else "$linkTarget/$suffix"
                    replaced = true
                    break
                }
                if (!replaced) return current
            }
            error("Ciclo de links simbólicos no rootfs.")
        }

        GZIPInputStream(BufferedInputStream(FileInputStream(archive))).use { gzip ->
            TarArchiveInputStream(gzip).use { tar ->
                while (true) {
                    val entry = tar.nextTarEntry ?: break
                    entries++
                    if (entries > MAX_ENTRIES) error("O rootfs contém entradas demais.")
                    // TAR archives commonly include a top-level "." or "./" directory entry.
                    // It represents the extraction root itself and must not be treated as a file path.
                    val rawName = entry.name.trim()
                    if (rawName == "." || rawName == "./" || rawName == "") {
                        if (!entry.isDirectory) error("Entrada raiz inválida no arquivo TAR.")
                        continue
                    }
                    val name = safeName(rawName)
                    if (entry.isSymbolicLink) {
                        val rawTarget = entry.linkName
                        val targetName = if (rawTarget.startsWith("/")) rawTarget.removePrefix("/")
                            else (name.substringBeforeLast('/', "").let { if (it.isEmpty()) "" else "$it/" } + rawTarget)
                        val normalized = java.nio.file.Paths.get(targetName).normalize().toString()
                        if (normalized == ".." || normalized.startsWith("../") || normalized.startsWith("/"))
                            error("Link simbólico escapa do rootfs: $name")
                        links[name] = normalized
                        pending += PendingLink(name, normalized)
                        continue
                    }
                    if (entry.isLink || (!entry.isDirectory && !entry.isFile))
                        error("Tipo de arquivo não permitido no rootfs: $name")
                    val resolved = resolveVirtual(name)
                    val output = root.resolve(resolved).normalize()
                    if (!output.startsWith(root)) error("Entrada escapa do rootfs: $name")
                    if (entry.isDirectory) {
                        Files.createDirectories(output)
                    } else {
                        expanded += entry.size
                        if (entry.size < 0 || expanded > MAX_EXPANDED_BYTES) error("Rootfs excede o limite de extração.")
                        Files.createDirectories(output.parent)
                        FileOutputStream(output.toFile()).use { out ->
                            tar.copyToBounded(out, entry.size)
                        }
                        output.toFile().setExecutable((entry.mode and 73) != 0, false)
                    }
                }
            }
        }

        // Create links only after regular content, so archive links cannot redirect file writes.
        for (link in pending) {
            val parentVirtual = link.path.substringBeforeLast('/', "")
            val linkName = link.path.substringAfterLast('/')
            val resolvedParent = if (parentVirtual.isEmpty()) "" else resolveVirtual(parentVirtual)
            val physicalLink = root.resolve(if (resolvedParent.isEmpty()) linkName else "$resolvedParent/$linkName").normalize()
            val parent = physicalLink.parent ?: error("Link sem diretório pai.")
            Files.createDirectories(parent)
            val physicalTarget = root.resolve(resolveVirtual(link.target)).normalize()
            if (!physicalTarget.startsWith(root)) error("Destino de link escapa do rootfs.")
            if (!Files.exists(physicalLink)) {
                Files.createSymbolicLink(physicalLink, parent.relativize(physicalTarget))
            }
        }
    }

    private fun TarArchiveInputStream.copyToBounded(output: FileOutputStream, expected: Long) {
        var copied = 0L
        val buffer = ByteArray(32768)
        while (copied < expected) {
            val count = read(buffer, 0, minOf(buffer.size.toLong(), expected - copied).toInt())
            if (count < 0) error("Arquivo TAR truncado.")
            output.write(buffer, 0, count)
            copied += count
        }
        output.fd.sync()
    }
}
