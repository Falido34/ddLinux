package dev.ddlinux.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import dev.ddlinux.app.runtime.LinuxRuntime
import dev.ddlinux.app.runtime.LinuxSessionManager
import dev.ddlinux.app.runtime.GraphicsDiagnostics
import dev.ddlinux.app.runtime.RuntimeProbeResult
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkInfo
import androidx.work.WorkManager
import dev.ddlinux.app.runtime.RootfsInstallWorker
import dev.ddlinux.app.runtime.DesktopPackInstallWorker
import dev.ddlinux.app.runtime.DesktopPackInstaller
import java.io.File
import dev.ddlinux.app.runtime.RuntimeLog
import dev.ddlinux.app.data.FlathubCatalog
import dev.ddlinux.app.data.LinuxApp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme(colorScheme = darkColorScheme()) { DdLinuxApp() } }
    }
}

@Composable
private fun DdLinuxApp() {
    var tab by remember { mutableIntStateOf(0) }
    Scaffold(bottomBar = {
        NavigationBar {
            val labels = listOf("Início", "Loja", "Desktop", "Terminal", "Ferramentas", "Drivers")
            val icons = listOf(Icons.Default.Home, Icons.Default.Store, Icons.Default.DesktopWindows, Icons.Default.Terminal, Icons.Default.Build, Icons.Default.Memory)
            labels.forEachIndexed { index, label ->
                NavigationBarItem(selected = tab == index, onClick = { tab = index },
                    icon = { Icon(icons[index], contentDescription = null) }, label = { Text(label) })
            }
        }
    }) { padding ->
        when (tab) {
            0 -> HomeScreen(Modifier.padding(padding))
            1 -> StoreScreen(Modifier.padding(padding))
            2 -> DesktopScreen(Modifier.padding(padding))
            3 -> TerminalScreen(Modifier.padding(padding))
            4 -> RuntimeScreen(Modifier.padding(padding))
            else -> GraphicsDriversScreen(Modifier.padding(padding))
        }
    }
}

@Composable
private fun HomeScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("ddLinux", style = MaterialTheme.typography.headlineLarge)
        Text("Sua loja de aplicativos Linux para Android", style = MaterialTheme.typography.titleMedium)
        Card {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Catálogo Flathub", style = MaterialTheme.typography.titleLarge)
                Text("Pesquisa online com filtro de aplicativos ARM64 (aarch64).")
                AssistChip(onClick = {}, label = { Text("Catálogo disponível") },
                    leadingIcon = { Icon(Icons.Default.CloudDone, contentDescription = null) })
            }
        }
        Card {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Runtime Linux", style = MaterialTheme.typography.titleLarge)
                Text("Arch Linux ARM64 com sessão gráfica KDE pelo compositor Wayland do DroidDeck.")
            }
        }
    }
}

@Composable
private fun StoreScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var query by remember { mutableStateOf("") }
    var apps by remember { mutableStateOf<List<LinuxApp>>(emptyList()) }
    var loading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    Column(modifier.fillMaxSize().padding(16.dp)) {
        Text("Flathub ARM64", style = MaterialTheme.typography.headlineMedium)
        Text("Resultados filtrados para aplicativos com build aarch64.", style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = query, onValueChange = { query = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text("Buscar aplicativos") }, singleLine = true,
            trailingIcon = {
                IconButton(enabled = !loading && query.isNotBlank(), onClick = {
                    scope.launch {
                        loading = true; error = null
                        try { apps = FlathubCatalog.search(query) }
                        catch (e: Exception) { error = e.message ?: "Falha ao consultar Flathub" }
                        finally { loading = false }
                    }
                }) { Icon(Icons.Default.Search, contentDescription = "Buscar") }
            })
        Spacer(Modifier.height(8.dp))
        if (loading) LinearProgressIndicator(Modifier.fillMaxWidth())
        error?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(vertical = 8.dp)) }
        if (apps.isEmpty() && !loading && error == null) {
            Text("Digite o nome de um aplicativo e toque na lupa para pesquisar.", modifier = Modifier.padding(top = 12.dp))
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(apps, key = { it.id }) { app ->
                Card {
                    Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(app.name, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                            if (app.verified) Icon(Icons.Default.Verified, contentDescription = "Publicador verificado", tint = MaterialTheme.colorScheme.primary)
                        }
                        Text(app.summary, style = MaterialTheme.typography.bodyMedium)
                        Text(app.developer ?: app.id, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("ARM64 • ${app.id}", style = MaterialTheme.typography.labelSmall)
                        Text("Instalação indisponível até conectar um runtime compatível.", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
        }
    }
}

@Composable
private fun RuntimeScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var showDiagnosticLog by remember { mutableStateOf(false) }
    var diagnosticLog by remember { mutableStateOf("") }
    val runtime = remember(context) { LinuxRuntime(context) }
    var report by remember(context) { mutableStateOf(runtime.inspect()) }
    var probe by remember { mutableStateOf<RuntimeProbeResult?>(null) }
    var probing by remember { mutableStateOf(false) }
    var graphicsDiagnostic by remember { mutableStateOf<String?>(null) }
    val sessionManager = remember(context) { LinuxSessionManager(context) }
    val scope = rememberCoroutineScope()
    val workInfos by remember(context) {
        WorkManager.getInstance(context)
            .getWorkInfosForUniqueWorkLiveData(RootfsInstallWorker.UNIQUE_WORK_NAME)
    }.observeAsState(initial = emptyList())
    val work = workInfos.firstOrNull()
    val installing = work?.state == WorkInfo.State.ENQUEUED ||
        work?.state == WorkInfo.State.RUNNING || work?.state == WorkInfo.State.BLOCKED
    val desktopWorkInfos by remember(context) {
        WorkManager.getInstance(context)
            .getWorkInfosForUniqueWorkLiveData(DesktopPackInstallWorker.UNIQUE_WORK_NAME)
    }.observeAsState(initial = emptyList())
    val desktopWork = desktopWorkInfos.firstOrNull()
    val desktopInstalling = desktopWork?.state == WorkInfo.State.ENQUEUED ||
        desktopWork?.state == WorkInfo.State.RUNNING || desktopWork?.state == WorkInfo.State.BLOCKED
    var desktopInstalled by remember(context) {
        mutableStateOf(
            File(context.filesDir, "linux/rootfs/${DesktopPackInstaller.MARKER}").let {
                it.isFile && runCatching { it.readText().trim() == DesktopPackInstaller.TAG }.getOrDefault(false)
            }
        )
    }
    val desktopStatus = when (desktopWork?.state) {
        WorkInfo.State.ENQUEUED -> "Instalação do KDE na fila…"
        WorkInfo.State.RUNNING -> desktopWork?.progress?.getString(DesktopPackInstallWorker.KEY_STAGE) ?: "Instalando KDE Plasma…"
        WorkInfo.State.SUCCEEDED, WorkInfo.State.FAILED, WorkInfo.State.CANCELLED ->
            desktopWork?.outputData?.getString(DesktopPackInstallWorker.KEY_RESULT)
        else -> null
    }
    LaunchedEffect(desktopWork?.id, desktopWork?.state) {
        if (desktopWork?.state == WorkInfo.State.SUCCEEDED) desktopInstalled = true
    }
    val installStatus = when (work?.state) {
        WorkInfo.State.ENQUEUED -> "Instalação na fila…"
        WorkInfo.State.RUNNING -> work?.progress?.getString(RootfsInstallWorker.KEY_STAGE) ?: "Instalando runtime Linux…"
        WorkInfo.State.SUCCEEDED, WorkInfo.State.FAILED, WorkInfo.State.CANCELLED ->
            work?.outputData?.getString(RootfsInstallWorker.KEY_RESULT)
        else -> null
    }

    LaunchedEffect(work?.id, work?.state) {
        if (work?.state == WorkInfo.State.SUCCEEDED) {
            report = runtime.inspect()
            probe = null
        }
    }

    val status = when (report.state) {
        dev.ddlinux.app.runtime.RuntimeState.UNSUPPORTED_ABI -> "Arquitetura não suportada"
        dev.ddlinux.app.runtime.RuntimeState.ENGINE_MISSING -> "Motor não integrado"
        dev.ddlinux.app.runtime.RuntimeState.LOADER_MISSING -> "Loader ELF não integrado"
        dev.ddlinux.app.runtime.RuntimeState.ENGINE_NOT_EXECUTABLE -> "Motor sem permissão de execução"
        dev.ddlinux.app.runtime.RuntimeState.ROOTFS_MISSING -> "Distribuição não instalada"
        dev.ddlinux.app.runtime.RuntimeState.ROOTFS_INCOMPLETE -> "Distribuição incompleta"
        dev.ddlinux.app.runtime.RuntimeState.READY -> "Arquivos encontrados"
    }
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Runtime Linux", style = MaterialTheme.typography.headlineMedium)
        Text("Diagnóstico do runtime Arch Linux ARM64 baseado no DroidDeck.")
        Card {
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(status, style = MaterialTheme.typography.titleLarge)
                Text(report.detail)
                Text("Arquitetura: ${report.architecture}")
                Text("Motor: ${report.enginePath ?: "não encontrado"}", style = MaterialTheme.typography.bodySmall)
                Text("Rootfs: ${report.rootfsPath}", style = MaterialTheme.typography.bodySmall)
            }
        }
        if (report.state == dev.ddlinux.app.runtime.RuntimeState.ROOTFS_MISSING || report.state == dev.ddlinux.app.runtime.RuntimeState.ROOTFS_INCOMPLETE) {
            Button(enabled = !installing, onClick = {
                val request = OneTimeWorkRequestBuilder<RootfsInstallWorker>().build()
                WorkManager.getInstance(context).enqueueUniqueWork(
                    RootfsInstallWorker.UNIQUE_WORK_NAME,
                    ExistingWorkPolicy.KEEP,
                    request
                )
            }, modifier = Modifier.fillMaxWidth()) {
                Text(if (installing) "Instalando Linux do DroidDeck…" else "Instalar Linux do DroidDeck ARM64")
            }
        }
        installStatus?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
        if (report.state == dev.ddlinux.app.runtime.RuntimeState.READY) {
            Card {
                Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Desktop KDE Plasma", style = MaterialTheme.typography.titleLarge)
                    Text(if (desktopInstalled) "Pacote desktop KDE instalado." else "Adiciona o ambiente gráfico KDE Plasma oficial do DroidDeck ao rootfs existente.")
                    Text("Download verificado: 928 MiB • exige pelo menos 5 GiB livres adicionais. Seus arquivos pessoais e o rootfs não serão apagados.", style = MaterialTheme.typography.bodySmall)
                    Button(
                        enabled = !desktopInstalling && !desktopInstalled,
                        onClick = {
                            val request = OneTimeWorkRequestBuilder<DesktopPackInstallWorker>().build()
                            WorkManager.getInstance(context).enqueueUniqueWork(
                                DesktopPackInstallWorker.UNIQUE_WORK_NAME,
                                ExistingWorkPolicy.KEEP,
                                request
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(when {
                            desktopInstalling -> "Instalando KDE Plasma…"
                            desktopInstalled -> "KDE Plasma instalado"
                            else -> "Instalar desktop KDE Plasma"
                        })
                    }
                    desktopStatus?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
                    if (desktopInstalling) LinearProgressIndicator(Modifier.fillMaxWidth())
                    Text("Depois de instalar, abra a aba Desktop para iniciar o KDE no visor Android pelo compositor Wayland do DroidDeck.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                }
            }
            OutlinedButton(enabled = !probing, onClick = {
                scope.launch {
                    probing = true
                    graphicsDiagnostic = null
                    try {
                        val result = sessionManager.runCommand(GraphicsDiagnostics.COMMAND, 45)
                        graphicsDiagnostic = result.output + if (result.success) "" else "\n[exit code: ${result.exitCode ?: "indisponível"}]"
                    } catch (e: Exception) {
                        graphicsDiagnostic = "Falha no diagnóstico: ${e.message ?: e.javaClass.simpleName}"
                    } finally {
                        probing = false
                    }
                }
            }, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Default.Memory, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(if (probing) "Analisando componentes…" else "Diagnosticar gráfico, áudio e GPU")
            }
            graphicsDiagnostic?.let { output ->
                Card {
                    Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Inventário do ambiente Linux", style = MaterialTheme.typography.titleMedium)
                        Text(output, style = MaterialTheme.typography.bodySmall)
                        Text("Este teste apenas verifica comandos, bibliotecas e dispositivos visíveis dentro do rootfs. Ele não inicia ainda o desktop nem comprova aceleração gráfica Android.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                        TextButton(onClick = { clipboard.setText(AnnotatedString(output)) }) {
                            Icon(Icons.Default.ContentCopy, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Copiar diagnóstico")
                        }
                    }
                }
            }
            Button(enabled = !probing, onClick = {
                scope.launch {
                    probing = true
                    probe = null
                    try { probe = runtime.testLinuxShell() }
                    catch (e: Exception) { RuntimeLog.write(context, "ERROR", "Falha no teste do shell Linux.", e); probe = RuntimeProbeResult(false, e.message ?: e.javaClass.simpleName, null) }
                    finally { probing = false }
                }
            }, modifier = Modifier.fillMaxWidth()) {
                Text(if (probing) "Testando shell Linux..." else "Testar shell Linux")
            }
        }
        if (installing) LinearProgressIndicator(Modifier.fillMaxWidth())
        Button(enabled = !probing && report.enginePath != null, onClick = {
            scope.launch {
                probing = true
                probe = null
                try { probe = runtime.testEngine() }
                catch (e: Exception) { RuntimeLog.write(context, "ERROR", "Falha no teste do motor PRoot.", e); probe = RuntimeProbeResult(false, e.message ?: e.javaClass.simpleName, null) }
                finally { probing = false }
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text(if (probing) "Testando motor..." else "Testar motor PRoot")
        }
        if (probing) LinearProgressIndicator(Modifier.fillMaxWidth())
        probe?.let { result ->
            Card {
                Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(if (result.success) "Executável iniciado" else "Falha no teste", style = MaterialTheme.typography.titleMedium,
                        color = if (result.success) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)
                    Text(result.output)
                    result.exitCode?.let { Text("Código de saída: $it", style = MaterialTheme.typography.labelSmall) }
                    Text("O teste do shell executa comandos dentro do rootfs pelo PRoot. Sucesso confirma o caminho básico de execução, mas não valida ainda interface gráfica, áudio ou GPU.", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        Text("A instalação roda como tarefa persistente em primeiro plano, com notificação do Android, mesmo se você sair desta tela.", style = MaterialTheme.typography.bodyMedium)
        Text("Base: Arch Linux ARM64 do DroidDeck (DroidDeck-Components). A imagem é baixada da release oficial, validada por SHA-256 e instalada no armazenamento privado do ddLinux.", style = MaterialTheme.typography.bodyMedium)
        OutlinedButton(onClick = {
            diagnosticLog = RuntimeLog.read(context)
            showDiagnosticLog = true
        }, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Default.Article, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Ver log de diagnóstico")
        }
    }
    if (showDiagnosticLog) {
        AlertDialog(
            onDismissRequest = { showDiagnosticLog = false },
            title = { Text("Log de diagnóstico") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Copie este conteúdo e envie aqui. O log inclui erros técnicos e informações do aparelho (modelo, Android e ABI).", style = MaterialTheme.typography.bodySmall)
                    Text(
                        diagnosticLog,
                        modifier = Modifier.fillMaxWidth().heightIn(max = 360.dp).verticalScroll(rememberScrollState()),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    clipboard.setText(AnnotatedString(diagnosticLog))
                    showDiagnosticLog = false
                }) { Text("Copiar log") }
            },
            dismissButton = {
                TextButton(onClick = { showDiagnosticLog = false }) { Text("Fechar") }
            }
        )
    }
}

@Composable
private fun PlaceholderScreen(title: String, message: String, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize().padding(20.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Icon(Icons.Default.Terminal, contentDescription = null, modifier = Modifier.size(48.dp))
            Text(title, style = MaterialTheme.typography.headlineSmall)
            Text(message)
        }
    }
}