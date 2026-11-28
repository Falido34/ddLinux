package dev.ddlinux.app.runtime

import android.content.Context
import android.os.StatFs
import java.io.BufferedInputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.RandomAccessFile
import java.nio.channels.OverlappingFileLockException
import java.net.HttpURLConnection
import java.net.URL
import java.nio.file.Files
import java.nio.file.Paths
import java.security.MessageDigest
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream
import com.github.luben.zstd.ZstdInputStream

data class RootfsInstallResult(val success: Boolean, val message: String)

class RootfsInstaller(private val context: Context) {
    companion object {
        // Same immutable ARM64 rootfs release used by DroidDeck (DroidDeck-Components/linuxfs.json).
        private const val VERSION = "linuxfs-r9"
        private const val ARCHIVE_URL = "https://github.com/Droid-Deck/DroidDeck-Components/releases/download/linuxfs-r9/linuxfs.tar.zst"
        private const val SHA256 = "d3240c1531531615b0dd06b6ad56e92db9015a8641eb18c3a613835ae45992e7"
        private const val MAX_ARCHIVE_BYTES = 1_200L * 1024 * 1024
        private const val MAX_EXPANDED_BYTES = 8L * 1024 * 1024 * 1024
        private const val MAX_ENTRIES = 400_000
    }

    suspend fun install(onProgress: suspend (String) -> Unit = {}): RootfsInstallResult = withContext(Dispatchers.IO) {
        suspend fun report(message: String) = withContext(Dispatchers.Main) { onProgress(message) }
        val linuxDir = File(context.filesDir, "linux")
        val archive = File(context.cacheDir, "droiddeck-linuxfs-r9.tar.zst")
        val staging = File(linuxDir, "rootfs-staging")
        val target = File(linuxDir, "rootfs")
        var lockFile: RandomAccessFile? = null
        var fileLock: java.nio.channels.FileLock? = null
        try {
            if (!linuxDir.exists() && !linuxDir.mkdirs()) error("Não foi possível criar o diretório Linux.")
            val installLockFile = RandomAccessFile(File(linuxDir, "install.lock"), "rw")
            lockFile = installLockFile
            while (fileLock == null) {
                kotlinx.coroutines.currentCoroutineContext().ensureActive()
                try { fileLock = installLockFile.channel.tryLock() } catch (_: OverlappingFileLockException) { }
                if (fileLock == null) kotlinx.coroutines.delay(500)
            }
            RuntimeLog.write(context, "INFO", "Bloqueio exclusivo de instalação adquirido.")
            if (isValidInstalledRootfs(target)) {
                report("Runtime Linux do DroidDeck já está instalado.")
                return@withContext RootfsInstallResult(true, "Runtime Arch Linux ARM64 do DroidDeck ($VERSION) já instalado e verificado.")
            }
            val free = StatFs(context.filesDir.absolutePath).availableBytes
            if (free < 5L * 1024 * 1024 * 1024) error("Espaço insuficiente: o runtime DroidDeck precisa de pelo menos 5 GB livres para instalação.")
            RuntimeLog.write(context, "INFO", "Iniciando instalação $VERSION; espaço livre=$free bytes")
            val validArchive = archive.isFile && archive.length() in 1..MAX_ARCHIVE_BYTES && sha256(archive).equals(SHA256, true)
            if (validArchive) {
                RuntimeLog.write(context, "INFO", "Arquivo compactado existente validado; reutilizando download.")
            } else {
                if (archive.exists()) archive.delete()
                report("Baixando runtime ARM64 oficial do DroidDeck (até 1,2 GB)…")
                val partial = File(context.cacheDir, archive.name + ".part")
                partial.delete()
                downloadFile(ARCHIVE_URL, partial)
                if (partial.length() !in 1..MAX_ARCHIVE_BYTES) error("Tamanho do arquivo compactado fora do limite permitido.")
                if (!partial.renameTo(archive)) error("Não foi possível finalizar o arquivo baixado.")
            }
            report("Verificando SHA-256 do runtime DroidDeck…")
            if (!sha256(archive).equals(SHA256, true)) {
                archive.delete()
                error("SHA-256 divergente. O arquivo foi rejeitado.")
            }
            report("Extraindo Arch Linux ARM do DroidDeck com validação de caminhos…")
            RuntimeLog.write(context, "INFO", "Extração iniciada; arquivo validado=${archive.length()} bytes.")
            if (staging.exists() && !staging.deleteRecursively()) error("Não foi possível limpar a extração anterior.")
            if (!staging.mkdirs()) error("Não foi possível preparar a extração.")
            extractSafely(archive, staging) { message ->
                RuntimeLog.write(context, "INFO", message)
                report(message)
            }
            RuntimeLog.write(context, "INFO", "Extração concluída; validando arquivos essenciais.")
            // Match DroidDeck runtime paths and accept the /usr/local/bin layout used by component builds.
            val shell = File(staging, "usr/bin/env")
            val session = File(staging, "usr/local/bin/droiddeck-session")
            val gamescopeCandidates = listOf(
                File(staging, "usr/bin/gamescope"),
                File(staging, "usr/games/gamescope"),
                File(staging, "usr/local/bin/gamescope")
            )
            val gamescope = gamescopeCandidates.firstOrNull { it.isFile }
            val missing = buildList {
                if (!shell.isFile) add("usr/bin/env")
                if (!session.isFile) add("usr/local/bin/droiddeck-session")
                if (gamescope == null) add("gamescope (usr/bin, usr/games ou usr/local/bin)")
            }
            if (missing.isNotEmpty()) {
                val details = "Validação do rootfs falhou; ausentes: " + missing.joinToString() +
                    ". Presentes: env=" + shell.exists() + ", session=" + session.exists() +
                    ", gamescope=" + gamescopeCandidates.joinToString { it.relativeTo(staging).path + ":" + it.exists() }
                RuntimeLog.write(context, "ERROR", details)
                error(details)
            }
            File(staging, ".version").writeText(VERSION)
            val backup = File(linuxDir, "rootfs-old")
            if (backup.exists() && !backup.deleteRecursively()) error("Não foi possível remover o rootfs anterior.")
            if (target.exists() && !target.renameTo(backup)) error("Não foi possível preservar a instalação anterior.")
            if (!staging.renameTo(target)) {
                if (backup.exists()) backup.renameTo(target)
                error("Não foi possível ativar o rootfs DroidDeck.")
            }
            backup.deleteRecursively()
            archive.delete()
            report("Runtime Linux do DroidDeck instalado.")
            RootfsInstallResult(true, "Runtime Arch Linux ARM64 do DroidDeck ($VERSION) instalado e verificado.")
        } catch (cancelled: CancellationException) {
            RuntimeLog.write(context, "WARN", "Instalação cancelada; arquivo baixado preservado para reutilização.", cancelled)
            staging.deleteRecursively()
            throw cancelled
        } catch (e: Exception) {
            RuntimeLog.write(context, "ERROR", "Erro durante instalação do rootfs.", e)
            staging.deleteRecursively()
            RootfsInstallResult(false, "${e.javaClass.simpleName}: ${e.message ?: "Falha desconhecida ao instalar o runtime DroidDeck."}")
        } finally {
            try { fileLock?.release() } catch (_: Exception) { }
            try { lockFile?.close() } catch (_: Exception) { }
        }
    }

    private fun isValidInstalledRootfs(root: File): Boolean =
        File(root, ".version").let { it.isFile && it.readText().trim() == VERSION } &&
            File(root, "usr/bin/env").isFile &&
            File(root, "usr/local/bin/droiddeck-session").isFile &&
            listOf("usr/bin/gamescope", "usr/games/gamescope", "usr/local/bin/gamescope")
                .any { File(root, it).isFile }

    private fun downloadFile(address: String, destination: File) {
        val connection = URL(address).openConnection() as HttpURLConnection
        connection.connectTimeout = 20_000
        connection.readTimeout = 60_000
        connection.instanceFollowRedirects = true
        try {
            if (connection.responseCode != HttpURLConnection.HTTP_OK) error("HTTP ${connection.responseCode} ao baixar o runtime DroidDeck.")
            val declared = connection.contentLengthLong
            if (declared > MAX_ARCHIVE_BYTES) error("O arquivo excede o limite de download.")
            connection.inputStream.use { input ->
                FileOutputStream(destination).use { output ->
                    val buffer = ByteArray(64 * 1024)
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
            val buffer = ByteArray(64 * 1024)
            while (true) {
                val count = input.read(buffer)
                if (count < 0) break
                digest.update(buffer, 0, count)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    private data class PendingLink(val path: String, val target: String)
    private data class PendingHardLink(val path: String, val target: String)

    private suspend fun extractSafely(archive: File, destination: File, onProgress: suspend (String) -> Unit) {
        val root = destination.toPath().toAbsolutePath().normalize()
        val links = linkedMapOf<String, String>()
        val pending = mutableListOf<PendingLink>()
        val pendingHardLinks = mutableListOf<PendingHardLink>()
        var expanded = 0L
        var entries = 0
        var lastReportedBytes = 0L
        var lastReportedEntries = 0
        onProgress("Iniciando leitura e extração do arquivo TAR compactado…")

        fun safeName(raw: String): String {
            val cleaned = raw.removePrefix("./").trimEnd('/')
            if (cleaned.isBlank() || cleaned.startsWith("/") || cleaned.split('/').any { it == ".." || it.isBlank() })
                error("Caminho inválido no arquivo TAR: $raw")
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

        RuntimeLog.write(context, "INFO", "Inicializando decodificador Zstandard nativo ARM64…")
        ZstdInputStream(BufferedInputStream(FileInputStream(archive), 1024 * 1024)).use { zstd ->
            RuntimeLog.write(context, "INFO", "Decodificador Zstandard inicializado; abrindo fluxo TAR…")
            TarArchiveInputStream(zstd, 1024 * 1024).use { tar ->
                while (true) {
                    kotlinx.coroutines.currentCoroutineContext().ensureActive()
                    val entry = tar.nextTarEntry ?: break
                    if (++entries > MAX_ENTRIES) error("O rootfs contém entradas demais.")
                    if (entries - lastReportedEntries >= 250 || expanded - lastReportedBytes >= 64L * 1024 * 1024) {
                        onProgress("Extraindo Linux: $entries entradas, ${expanded / (1024 * 1024)} MiB; arquivo: ${entry.name.take(100)}")
                        lastReportedEntries = entries
                        lastReportedBytes = expanded
                    }
                    val raw = entry.name.trim()
                    if (raw == "." || raw == "./" || raw.isEmpty()) {
                        if (!entry.isDirectory) error("Entrada raiz inválida no TAR.")
                        continue
                    }
                    val name = safeName(raw)
                    if (entry.isSymbolicLink) {
                        val rawTarget = entry.linkName
                        val joined = if (rawTarget.startsWith("/")) rawTarget.removePrefix("/")
                            else name.substringBeforeLast('/', "").let { parent -> if (parent.isEmpty()) rawTarget else "$parent/$rawTarget" }
                        val normalized = Paths.get(joined).normalize().toString()
                        if (normalized == ".." || normalized.startsWith("../") || normalized.startsWith("/"))
                            error("Link simbólico escapa do rootfs: $name")
                        links[name] = normalized
                        pending += PendingLink(name, normalized)
                        continue
                    }
                    if (entry.isLink) {
                        // Arch Linux uses TAR hard links for some glibc/getconf entries.
                        val targetName = safeName(entry.linkName)
                        pendingHardLinks += PendingHardLink(name, targetName)
                        continue
                    }
                    if (!entry.isDirectory && !entry.isFile)
                        error("Tipo de arquivo não permitido no rootfs: $name")
                    val resolved = resolveVirtual(name)
                    val output = root.resolve(resolved).normalize()
                    if (!output.startsWith(root)) error("Entrada escapa do rootfs: $name")
                    if (entry.isDirectory) {
                        Files.createDirectories(output)
                    } else {
                        if (entry.size < 0 || expanded + entry.size > MAX_EXPANDED_BYTES) error("Rootfs excede o limite de extração.")
                        expanded += entry.size
                        Files.createDirectories(output.parent)
                        FileOutputStream(output.toFile()).use { out ->
                            var copied = 0L
                            var lastFileReport = 0L
                            val buffer = ByteArray(64 * 1024)
                            while (copied < entry.size) {
                                kotlinx.coroutines.currentCoroutineContext().ensureActive()
                                val count = tar.read(buffer, 0, minOf(buffer.size.toLong(), entry.size - copied).toInt())
                                if (count < 0) error("Arquivo TAR truncado: $name")
                                out.write(buffer, 0, count)
                                copied += count
                                if (copied - lastFileReport >= 64L * 1024 * 1024) {
                                    onProgress("Extraindo Linux: $entries arquivos/entradas, ${(expanded - entry.size + copied) / (1024 * 1024)} MiB escritos; arquivo atual: ${name.take(100)}")
                                    lastFileReport = copied
                                }
                            }
                        }
                        output.toFile().setExecutable((entry.mode and 73) != 0, false)
                    }
                }
            }
        }

        onProgress("Arquivos extraídos; processando ${pendingHardLinks.size} hard links…")
        val unresolved = pendingHardLinks.toMutableList()
        while (unresolved.isNotEmpty()) {
            kotlinx.coroutines.currentCoroutineContext().ensureActive()
            var created = 0
            val iterator = unresolved.iterator()
            while (iterator.hasNext()) {
                val link = iterator.next()
                val linkPath = root.resolve(link.path).normalize()
                val targetPath = root.resolve(link.target).normalize()
                if (!linkPath.startsWith(root) || !targetPath.startsWith(root))
                    error("Hard link escapa do rootfs: ${link.path}")
                fun hasSymlinkComponent(path: java.nio.file.Path): Boolean {
                    var current = root
                    for (part in root.relativize(path)) {
                        current = current.resolve(part)
                        if (Files.isSymbolicLink(current)) return true
                    }
                    return false
                }
                if (hasSymlinkComponent(targetPath) || hasSymlinkComponent(linkPath))
                    error("Hard link atravessa link simbólico: ${link.path}")
                if (!Files.exists(targetPath, java.nio.file.LinkOption.NOFOLLOW_LINKS)) continue
                if (!Files.isRegularFile(targetPath, java.nio.file.LinkOption.NOFOLLOW_LINKS))
                    error("Destino de hard link não é arquivo regular: ${link.target}")
                Files.createDirectories(linkPath.parent)
                if (Files.exists(linkPath, java.nio.file.LinkOption.NOFOLLOW_LINKS))
                    error("Destino de hard link já existe: ${link.path}")
                // Android app sandboxes/filesystems may deny inode hard links even
                // when both paths are inside filesDir. Materialize TAR hard links
                // as independent regular-file copies; this avoids requiring link(2).
                val targetFile = targetPath.toFile()
                val linkFile = linkPath.toFile()
                val targetLength = targetFile.length()
                if (expanded + targetLength > MAX_EXPANDED_BYTES)
                    error("Rootfs excede o limite ao materializar hard link: " + link.path)
                Files.copy(targetPath, linkPath)
                expanded += targetLength
                linkFile.setExecutable(targetFile.canExecute(), false)
                iterator.remove()
                created++
            }
            if (created == 0)
                error("Hard link aponta para arquivo ausente ou inválido: ${unresolved.first().target}")
        }

        onProgress("Arquivos extraídos; processando ${pending.size} links simbólicos…")
        for (link in pending) {
            kotlinx.coroutines.currentCoroutineContext().ensureActive()
            val parentVirtual = link.path.substringBeforeLast('/', "")
            val leaf = link.path.substringAfterLast('/')
            val parentResolved = if (parentVirtual.isEmpty()) "" else resolveVirtual(parentVirtual)
            val physicalLink = root.resolve(if (parentResolved.isEmpty()) leaf else "$parentResolved/$leaf").normalize()
            if (!physicalLink.startsWith(root)) error("Link escapa do rootfs: ${link.path}")
            Files.createDirectories(physicalLink.parent)
            val target = root.resolve(resolveVirtual(link.target)).normalize()
            if (!target.startsWith(root)) error("Destino de link escapa do rootfs: ${link.path}")
            if (!Files.exists(physicalLink)) Files.createSymbolicLink(physicalLink, physicalLink.parent.relativize(target))
        }
    }
}
