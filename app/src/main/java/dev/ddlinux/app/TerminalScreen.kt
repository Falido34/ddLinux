package dev.ddlinux.app

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import dev.ddlinux.app.runtime.LinuxSessionManager
import kotlinx.coroutines.launch

@Composable
fun TerminalScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val manager = remember(context) { LinuxSessionManager(context) }
    val scope = rememberCoroutineScope()
    var command by remember { mutableStateOf("uname -a && cat /etc/os-release") }
    var output by remember { mutableStateOf("Terminal ddLinux\nComandos são executados no Arch Linux ARM64 instalado pelo PRoot.\n") }
    var running by remember { mutableStateOf(false) }

    Column(
        modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Terminal Linux", style = MaterialTheme.typography.headlineMedium)
        Text("Primeira etapa da sessão DroidDeck: execução de comandos no rootfs persistente.")
        OutlinedTextField(
            value = command,
            onValueChange = { command = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Comando Linux") },
            minLines = 2,
            maxLines = 4
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                enabled = !running && command.isNotBlank(),
                onClick = {
                    val requested = command
                    scope.launch {
                        running = true
                        output += "\n$ $requested\n"
                        try {
                            val result = manager.runCommand(requested)
                            output += result.output + "\n[exit: ${result.exitCode ?: "timeout/erro"}]\n"
                        } finally {
                            running = false
                        }
                    }
                }
            ) { Text(if (running) "Executando…" else "Executar") }
            TextButton(enabled = !running, onClick = { output = "Terminal limpo.\n" }) { Text("Limpar") }
        }
        if (running) androidx.compose.material3.LinearProgressIndicator(Modifier.fillMaxWidth())
        Card(Modifier.weight(1f).fillMaxWidth()) {
            Text(
                output,
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
