package dev.ddlinux.app

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import dev.ddlinux.app.runtime.GraphicsDriverManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun GraphicsDriversScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var status by remember { mutableStateOf(GraphicsDriverManager.status(context)) }
    var importing by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    var selectedAndroid by remember { mutableStateOf(true) }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) scope.launch {
            importing = true
            message = null
            try {
                message = withContext(Dispatchers.IO) {
                    GraphicsDriverManager.import(context, uri, selectedAndroid)
                }
                status = GraphicsDriverManager.status(context)
            } catch (t: Throwable) {
                message = "Falha na importação: ${t.message ?: t.javaClass.simpleName}"
            } finally { importing = false }
        }
    }

    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Drivers gráficos", style = MaterialTheme.typography.headlineMedium)
        Text("Importe separadamente o driver que desenha o desktop Android e o driver Vulkan usado pelos aplicativos Linux.")
        Card {
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                    Icon(Icons.Default.PhoneAndroid, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Turnip Android • compositor da tela", style = MaterialTheme.typography.titleMedium)
                }
                Text("Pacote Android/Bionic do DroidDeck. Deve conter meta.json com libraryName e a biblioteca indicada.")
                Text(if (status.androidInstalled) "Estado: instalado e validado" else "Estado: nenhum pacote importado")
                Button(enabled = !importing, onClick = {
                    selectedAndroid = true
                    picker.launch(arrayOf("*/*"))
                }, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.FileOpen, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Importar Turnip Android")
                }
            }
        }
        Card {
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                    Icon(Icons.Default.Memory, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Turnip Linux • GPU dos aplicativos", style = MaterialTheme.typography.titleMedium)
                }
                Text("Pacote Linux ARM64/glibc com libvulkan_freedreno.so e um manifesto ICD Vulkan JSON que aponta para essa biblioteca.")
                Text(if (status.linuxInstalled) "Estado: instalado • ICD: ${status.linuxIcd}" else "Estado: nenhum pacote importado")
                Button(enabled = !importing, onClick = {
                    selectedAndroid = false
                    picker.launch(arrayOf("*/*"))
                }, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.FileOpen, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Importar Turnip Linux")
                }
            }
        }
        if (importing) {
            LinearProgressIndicator(Modifier.fillMaxWidth())
            Text("Validando e instalando pacote…")
        }
        message?.let { Text(it, color = if (it.startsWith("Falha")) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary) }
        Text("Formatos aceitos: .tar.zst e .zip. O pacote precisa ser compatível com ARM64. A importação valida os arquivos antes de substituir a versão anterior.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
        OutlinedButton(onClick = { status = GraphicsDriverManager.status(context) }, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Default.Refresh, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Atualizar estado dos drivers")
        }
    }
}