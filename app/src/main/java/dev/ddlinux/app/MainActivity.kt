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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
            val labels = listOf("Início", "Loja", "Instalados", "Ferramentas")
            val icons = listOf(Icons.Default.Home, Icons.Default.Store, Icons.Default.Apps, Icons.Default.Build)
            labels.forEachIndexed { index, label ->
                NavigationBarItem(selected = tab == index, onClick = { tab = index },
                    icon = { Icon(icons[index], contentDescription = null) }, label = { Text(label) })
            }
        }
    }) { padding ->
        when (tab) {
            0 -> HomeScreen(Modifier.padding(padding))
            1 -> StoreScreen(Modifier.padding(padding))
            2 -> PlaceholderScreen("Aplicativos instalados", "A integração com o runtime ainda não está disponível.", Modifier.padding(padding))
            else -> PlaceholderScreen("Runtime Linux", "O ddLinux ainda não tem uma API pública autorizada para controlar o runtime do DroidDeck.", Modifier.padding(padding))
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
                Text("A conexão para instalar e executar aplicativos ainda está em desenvolvimento.")
            }
        }
    }
}

@Composable
private fun StoreScreen(modifier: Modifier = Modifier) {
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
private fun PlaceholderScreen(title: String, message: String, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize().padding(20.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Icon(Icons.Default.Terminal, contentDescription = null, modifier = Modifier.size(48.dp))
            Text(title, style = MaterialTheme.typography.headlineSmall)
            Text(message)
        }
    }
}
