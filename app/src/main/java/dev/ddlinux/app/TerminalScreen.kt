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
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import dev.ddlinux.app.runtime.LinuxInteractiveSession
import kotlinx.coroutines.launch

@Composable
fun TerminalScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val session = remember(context) { LinuxInteractiveSession(context) }
    var command by remember { mutableStateOf("uname -a && cat /etc/os-release") }
    var output by remember { mutableStateOf("Terminal ddLinux\nA sessão mantém o mesmo shell entre comandos.\n") }
    var starting by remember { mutableStateOf(false) }
    var sessionRunning by remember { mutableStateOf(false) }

    DisposableEffect(session) {
        onDispose { session.stop() }
    }

    Column(
        modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Terminal Linux", style = MaterialTheme.typography.headlineMedium)
        Text(
            if (sessionRunning) "Sessão ativa • diretório e variáveis permanecem entre comandos."
            else "Inicie uma sessão persistente no Arch Linux ARM64."
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                enabled = !starting && !sessionRunning,
                onClick = {
                    scope.launch {
                        starting = true
                        val started = session.start(
                            onOutput = { chunk -> scope.launch { output += chunk } },
                            onExit = { code ->
                                scope.launch {
                                    sessionRunning = false
                                    output += "\n[ Sessão encerrada • código: ${code ?: "indisponível"} ]\n"
                                }
                            }
                        )
                        sessionRunning = started
                        starting = false
                    }
                }
            ) { Text(if (starting) "Iniciando…" else "Iniciar sessão") }
            TextButton(
                enabled = sessionRunning,
                onClick = {
                    session.stop()
                    sessionRunning = false
                    output += "\n[ Sessão encerrada pelo usuário ]\n"
                }
            ) { Text("Encerrar") }
            TextButton(onClick = { output = "Terminal limpo.\n" }) { Text("Limpar") }
        }
        OutlinedTextField(
            value = command,
            onValueChange = { command = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Comando Linux") },
            minLines = 1,
            maxLines = 3,
            enabled = sessionRunning
        )
        Button(
            enabled = sessionRunning && command.isNotBlank(),
            onClick = {
                val requested = command
                output += "\n# $requested\n"
                if (!session.send(requested)) {
                    output += "[Não foi possível enviar o comando. Verifique se a sessão continua ativa.]\n"
                }
                command = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Enviar comando") }
        if (starting) LinearProgressIndicator(Modifier.fillMaxWidth())
        Card(Modifier.weight(1f).fillMaxWidth()) {
            Text(
                output,
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
