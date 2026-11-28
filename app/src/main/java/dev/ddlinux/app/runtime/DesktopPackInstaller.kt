package dev.ddlinux.app.runtime

import android.content.Context
import android.os.StatFs
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.RandomAccessFile
import java.net.HttpURLConnection
import java.net.URL
import java.nio.file.FileVisitResult
import java.nio.file.Files
import java.nio.file.LinkOption
import java.nio.file.Path
import java.nio.file.SimpleFileVisitor
import java.nio.file.attribute.BasicFileAttributes
import java.security.MessageDigest
import kotlinx.coroutines.Job
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext

data class DesktopInstallResult(val success: Boolean, val message: String)

/** Installs the pinned official DroidDeck KDE package into the existing Arch rootfs. */
class DesktopPackInstaller(private val context: Context) {
    companion object {
        const val TAG = "desktop-kde-r3"
        const val SIZE = 972_598_429L
        const val SHA256 = "8b7142fcec8d86143ae39fc14ffc86907d30d9a5b5a45f49cb1b55109d6fc4eb"
        const val DOWNLOAD_URL = "https://github.com/Droid-Deck/DroidDeck-Components/releases/download/desktop-kde-r3/desktop-kde.tar.zst"
        const val MARKER = ".droiddeck-pkg-desktop-kde"
        private const val MIN_EXTRA_SPACE = 5L * 1024 * 1024 * 1024
    }

    suspend fun install(onProgress: suspend (String) -> Unit = {}): DesktopInstallResult = withContext(Dispatchers.IO) {
        val linuxDir = File(context.filesDir, "linux")
        val root = File(linuxDir, "rootfs")
        val archive = File(context.cacheDir, "ddlinux-desktop-kde-r3.tar.zst")
        val partial = File(context.cacheDir, archive.name + ".part")
        val staging = File(linuxDir, "desktop-staging")
        var lockFile: RandomAccessFile? = null
        var fileLock: java.nio.channels.FileLock? = null
        try {
            if (!root.isDirectory || !File(root, "etc/os-release").isFile)
                error("Instale e valide o runtime Arch Linux ARM64 antes do desktop.")
            val lock = RandomAccessFile(File(linuxDir, "install.lock"), "rw")
            lockFile = lock
            while (fileLock == null) {
                currentCoroutineContext().ensureActive()
                try { fileLock = lock.channel.tryLock() } catch (_: java.nio.channels.OverlappingFileLockException) { }
                if (fileLock == null) kotlinx.coroutines.delay(500)
            }
            onProgress("Instalando ferramentas oficiais de integração DroidDeck…")
            val integrationFiles = DroidDeckIntegrationInstaller.install(context, root)
            RuntimeLog.write(context, "INFO", "Camada de integração DroidDeck instalada: ${integrationFiles.size} arquivos.")

            val marker = File(root, MARKER)
            if (marker.isFile && marker.readText().trim() == TAG &&
                File(root, "usr/bin/kwin_wayland").isFile &&
                File(root, "usr/bin/startplasma-wayland").isFile &&
                DroidDeckIntegrationInstaller.isInstalled(root)) {
                onProgress("KDE e integração DroidDeck já estão instalados e verificados.")
                return@withContext DesktopInstallResult(true, "KDE Plasma $TAG e integração DroidDeck já instalados.")
            }

            val free = StatFs(context.filesDir.absolutePath).availableBytes
            if (free < SIZE + MIN_EXTRA_SPACE)
                error("Espaço insuficiente: o desktop precisa de aproximadamente 928 MiB para download e 5 GiB livres para extração.")

            if (!archive.isFile || archive.length() != SIZE || sha256(archive) != SHA256) {
                archive.delete()
                partial.delete()
                onProgress("Baixando desktop KDE Plasma oficial (aprox. 928 MiB)…")
                download(partial, onProgress)
                if (partial.length() != SIZE) error("Tamanho do pacote KDE divergente: ${partial.length()} bytes.")
                if (sha256(partial) != SHA256) error("SHA-256 do pacote KDE divergente; arquivo rejeitado.")
                if (!partial.renameTo(archive)) error("Não foi possível finalizar o pacote KDE baixado.")
            }
            onProgress("Verificando pacote KDE…")
            if (archive.length() != SIZE || sha256(archive) != SHA256)
                error("O pacote KDE não passou na verificação SHA-256.")
            if (staging.exists() && !staging.deleteRecursively()) error("Não foi possível limpar a extração temporária anterior.")
            if (!staging.mkdirs()) error("Não foi possível criar a área temporária do desktop.")
            onProgress("Extraindo KDE Plasma em área temporária segura…")
            RootfsInstaller(context).extractSafely(archive, staging) { onProgress(it) }
            onProgress("Integrando os arquivos do KDE ao rootfs existente…")
            mergeTree(staging.toPath(), root.toPath(), currentCoroutineContext()[Job])
            if (!File(root, "usr/bin/kwin_wayland").isFile ||
                !File(root, "usr/bin/startplasma-wayland").isFile)
                error("Os executáveis essenciais do KDE não foram encontrados após a extração.")
            if (!DroidDeckIntegrationInstaller.isInstalled(root))
                error("A camada de integração DroidDeck não passou na validação; droiddeck-desktop ou auxiliares ausentes.")
            File(root, MARKER).writeText(TAG + "\n")
            FileOutputStream(File(root, MARKER), true).use { it.fd.sync() }
            staging.deleteRecursively()
            archive.delete()
            onProgress("KDE Plasma instalado. O runtime Linux e a pasta pessoal foram preservados.")
            DesktopInstallResult(true, "Desktop KDE Plasma $TAG instalado no runtime existente.")
        } catch (cancelled: kotlinx.coroutines.CancellationException) {
            staging.deleteRecursively()
            throw cancelled
        } catch (error: Exception) {
            RuntimeLog.write(context, "ERROR", "Falha ao instalar o desktop KDE.", error)
            DesktopInstallResult(false, "${error.javaClass.simpleName}: ${error.message ?: "Falha ao instalar o desktop KDE."}")
        } finally {
            try { fileLock?.release() } catch (_: Exception) { }
            try { lockFile?.close() } catch (_: Exception) { }
        }
    }

    private suspend fun download(destination: File, onProgress: suspend (String) -> Unit) {
        val connection = URL(DOWNLOAD_URL).openConnection() as HttpURLConnection
        connection.connectTimeout = 20_000
        connection.readTimeout = 60_000
        connection.instanceFollowRedirects = true
        try {
            if (connection.responseCode != HttpURLConnection.HTTP_OK)
                error("HTTP ${connection.responseCode} ao baixar o pacote KDE.")
            val declared = connection.contentLengthLong
            if (declared > 0 && declared != SIZE) error("O servidor informou tamanho inesperado para o pacote KDE.")
            connection.inputStream.use { input ->
                FileOutputStream(destination).use { output ->
                    val buffer = ByteArray(128 * 1024)
                    var total = 0L
                    var last = 0L
                    while (true) {
                        currentCoroutineContext().ensureActive()
                        val count = input.read(buffer)
                        if (count < 0) break
                        total += count
                        if (total > SIZE) error("Download do KDE excedeu o tamanho permitido.")
                        output.write(buffer, 0, count)
                        if (total - last >= 32L * 1024 * 1024) {
                            onProgress("Baixando desktop KDE: ${total / (1024 * 1024)} / ${SIZE / (1024 * 1024)} MiB")
                            last = total
                        }
                    }
                    output.fd.sync()
                }
            }
        } finally { connection.disconnect() }
    }

    private fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        FileInputStream(file).use { input ->
            val buffer = ByteArray(128 * 1024)
            while (true) {
                val n = input.read(buffer)
                if (n < 0) break
                digest.update(buffer, 0, n)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    private fun mergeTree(source: Path, destination: Path, job: Job?) {
        val root = destination.toAbsolutePath().normalize()
        fun ensureParents(path: Path) {
            val normalized = path.toAbsolutePath().normalize()
            if (!normalized.startsWith(root)) error("Destino do desktop escapou do rootfs.")
            var current = root
            for (part in root.relativize(normalized)) {
                current = current.resolve(part)
                if (Files.exists(current, LinkOption.NOFOLLOW_LINKS)) {
                    if (Files.isSymbolicLink(current) || !Files.isDirectory(current, LinkOption.NOFOLLOW_LINKS))
                        error("Diretório inseguro no rootfs ao integrar KDE: $current")
                } else Files.createDirectory(current)
            }
        }
        Files.walkFileTree(source, object : SimpleFileVisitor<Path>() {
            override fun preVisitDirectory(dir: Path, attrs: BasicFileAttributes): FileVisitResult {
                job?.ensureActive()
                val relative = source.relativize(dir)
                if (relative.toString().isNotEmpty()) ensureParents(root.resolve(relative))
                return FileVisitResult.CONTINUE
            }

            override fun visitFile(file: Path, attrs: BasicFileAttributes): FileVisitResult {
                job?.ensureActive()
                val relative = source.relativize(file)
                val target = root.resolve(relative).normalize()
                if (!target.startsWith(root)) error("Arquivo do KDE escapou do rootfs.")
                ensureParents(target.parent)
                if (Files.isSymbolicLink(file)) {
                    val link = Files.readSymbolicLink(file)
                    if (!target.parent.resolve(link).normalize().startsWith(root))
                        error("Link simbólico do KDE escapa do rootfs: $relative")
                    if (Files.exists(target, LinkOption.NOFOLLOW_LINKS)) Files.delete(target)
                    Files.createSymbolicLink(target, link)
                } else if (attrs.isRegularFile) {
                    Files.copy(file, target, java.nio.file.StandardCopyOption.REPLACE_EXISTING,
                        java.nio.file.StandardCopyOption.COPY_ATTRIBUTES)
                    target.toFile().setExecutable(file.toFile().canExecute(), false)
                } else error("Tipo de arquivo não permitido no pacote KDE: $relative")
                return FileVisitResult.CONTINUE
            }
        })
    }
}
