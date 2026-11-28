package dev.ddlinux.app

import android.graphics.PixelFormat
import android.view.MotionEvent
import android.view.Surface
import android.view.SurfaceHolder
import android.view.SurfaceView
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import dev.ddlinux.app.runtime.WaylandDesktopController
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun DesktopScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val controller = remember(context) { WaylandDesktopController(context) }
    val scope = rememberCoroutineScope()
    var status by remember { mutableStateOf("Preparando tela gráfica…") }
    var busy by remember { mutableStateOf(false) }
    var displaySurface by remember { mutableStateOf<Surface?>(null) }

    DisposableEffect(controller) {
        onDispose { controller.stop() }
    }

    Column(modifier.fillMaxSize().padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Desktop Linux", style = MaterialTheme.typography.titleLarge)
            Text("Wayland • KDE", style = MaterialTheme.typography.labelMedium)
        }
        Card(Modifier.fillMaxWidth()) {
            Text(status, Modifier.padding(10.dp), style = MaterialTheme.typography.bodySmall)
        }
        AndroidView(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            factory = { ctx ->
                SurfaceView(ctx).apply {
                    holder.setFormat(PixelFormat.OPAQUE)
                    holder.addCallback(object : SurfaceHolder.Callback {
                        override fun surfaceCreated(holder: SurfaceHolder) {
                            displaySurface = holder.surface
                            busy = true
                            status = "Iniciando compositor DroidDeck e sessão KDE…"
                            scope.launch {
                                try {
                                    val result = withContext(Dispatchers.IO) { controller.start(holder.surface) }
                                    status = result
                                } catch (t: Throwable) {
                                    status = "Falha ao iniciar Linux gráfico: ${t.message ?: t.javaClass.simpleName}"
                                } finally {
                                    busy = false
                                }
                            }
                        }

                        override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
                            controller.updateSurface(holder.surface)
                        }

                        override fun surfaceDestroyed(holder: SurfaceHolder) {
                            controller.stop()
                            displaySurface = null
                            status = "Sessão gráfica pausada."
                        }
                    })
                    setOnTouchListener { _, event ->
                        if (event.actionMasked == MotionEvent.ACTION_CANCEL) {
                            controller.sendTouch(event.actionMasked, 0, event.x.toInt(), event.y.toInt())
                        } else {
                            controller.sendTouch(
                                event.actionMasked,
                                event.getPointerId(event.actionIndex),
                                event.x.toInt(),
                                event.y.toInt()
                            )
                        }
                        true
                    }
                }
            }
        )
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(enabled = !busy && displaySurface != null, onClick = {
                val surface = displaySurface
                if (surface != null) scope.launch {
                    busy = true
                    try { status = withContext(Dispatchers.IO) { controller.start(surface) } }
                    catch (t: Throwable) { status = "Falha ao retomar: ${t.message ?: t.javaClass.simpleName}" }
                    finally { busy = false }
                }
            }, modifier = Modifier.weight(1f)) { Text("Iniciar / retomar") }
            OutlinedButton(onClick = {
                controller.stop()
                status = "Sessão Linux encerrada."
            }, modifier = Modifier.weight(1f)) { Text("Encerrar") }
        }
    }
}
