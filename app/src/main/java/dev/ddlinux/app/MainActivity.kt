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

private data class LinuxApp(val name: String, val description: String, val category: String)
private val demoApps = listOf(
    LinuxApp("GIMP", "Editor de imagens avançado", "Gráficos"),
    LinuxApp("LibreOffice", "Pacote de produtividade", "Escritório"),
    LinuxApp("VLC", "Reprodutor multimídia", "Multimídia"),
    LinuxApp("Krita", "Pintura e ilustração digital", "Gráficos"),
    LinuxApp("Audacity", "Editor de áudio", "Multimídia")
)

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
            labels.forEachIndexed { i, label ->
                NavigationBarItem(selected = tab == i, onClick = { tab = i },
                    icon = { Icon(icons[i], contentDescription = null) }, label = { Text(label) })
            }
        }
    }) { padding ->
        when (tab) {
            0 -> HomeScreen(Modifier.padding(padding))
            1 -> StoreScreen(Modifier.padding(padding))
            2 -> EmptyScreen("Aplicativos instalados", Modifier.padding(padding))
            else -> EmptyScreen("Ferramentas do runtime", Modifier.padding(padding))
        }
    }
}

@Composable
private fun HomeScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("ddLinux", style = MaterialTheme.typography.headlineLarge)
        Text("Aplicativos Linux no Android", style = MaterialTheme.typography.titleMedium)
        Card {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Runtime Linux", style = MaterialTheme.typography.titleLarge)
                Text("Aguardando conexão com um runtime compatível.")
                AssistChip(onClick = {}, label = { Text("Não conectado") },
                    leadingIcon = { Icon(Icons.Default.Warning, contentDescription = null) })
            }
        }
        Text("Explore aplicativos Linux pela loja.", style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun StoreScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(16.dp)) {
        Text("Loja Linux", style = MaterialTheme.typography.headlineMedium)
        Text("Catálogo demonstrativo — instalações reais ainda não estão habilitadas.",
            style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(12.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(demoApps) { app ->
                Card {
                    Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(app.name, style = MaterialTheme.typography.titleMedium)
                            Text(app.description, style = MaterialTheme.typography.bodyMedium)
                            Text(app.category, style = MaterialTheme.typography.labelSmall)
                        }
                        TextButton(onClick = {}, enabled = false) { Text("Em breve") }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyScreen(title: String, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize().padding(20.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Terminal, contentDescription = null, modifier = Modifier.size(48.dp))
            Spacer(Modifier.height(12.dp))
            Text(title, style = MaterialTheme.typography.headlineSmall)
            Text("Disponível nas próximas etapas.")
        }
    }
}
