package com.droiddeck.launcher

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import com.droiddeck.launcher.runtime.GuestCommand
import com.droiddeck.launcher.runtime.LinuxRuntime
import com.droiddeck.launcher.runtime.LinuxRuntimeInstaller
import com.droiddeck.launcher.runtime.UserApps
import com.droiddeck.launcher.session.SessionService
import com.droiddeck.launcher.session.SessionState
import java.io.File
import java.util.concurrent.atomic.AtomicBoolean

class LinuxProgramsActivity : Activity() {
    private val bg = Color.rgb(16, 17, 22)
    private val panel = Color.rgb(36, 38, 48)
    private val blue = Color.rgb(138, 180, 255)
    private val muted = Color.rgb(183, 187, 197)
    private lateinit var content: LinearLayout
    private var installing = false

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private fun rounded(color: Int) = GradientDrawable().apply { setColor(color); cornerRadius = dp(16).toFloat() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(18), dp(20), dp(18), dp(24)); setBackgroundColor(bg) }
        val scroll = ScrollView(this).apply { isFillViewport = true; addView(content) }
        content.addView(TextView(this).apply { text = "Programas Linux"; textSize = 25f; setTextColor(Color.WHITE); typeface = Typeface.DEFAULT_BOLD }, full())
        content.addView(TextView(this).apply { text = "Instale aplicativos pelo APT e abra seus programas por aqui."; textSize = 13f; setTextColor(muted); setPadding(0, dp(5), 0, dp(18)) }, full())

        val installCard = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; background = rounded(panel); setPadding(dp(14), dp(14), dp(14), dp(14)) }
        installCard.addView(TextView(this).apply { text = "Instalar programa"; textSize = 17f; setTextColor(Color.WHITE); typeface = Typeface.DEFAULT_BOLD }, full())
        val packageName = EditText(this).apply {
            hint = "Nome do pacote (ex.: gimp, vlc, firefox)"; setHintTextColor(muted); setTextColor(Color.WHITE)
            textSize = 14f; singleLine = true; setPadding(dp(10), dp(8), dp(10), dp(8)); background = rounded(Color.rgb(48, 51, 62))
        }
        installCard.addView(packageName, LinearLayout.LayoutParams(-1, dp(52)).apply { topMargin = dp(12) })
        val install = actionButton("Instalar pelo APT") { installPackage(packageName.text.toString()) }
        installCard.addView(install, LinearLayout.LayoutParams(-1, dp(48)).apply { topMargin = dp(10) })
        content.addView(installCard, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(18) })

        content.addView(TextView(this).apply { text = "Seus programas"; textSize = 18f; setTextColor(Color.WHITE); typeface = Typeface.DEFAULT_BOLD; setPadding(0, 0, 0, dp(8)) }, full())
        content.addView(TextView(this).apply { text = "Os aplicativos importados e instalados pelo gerenciador do ddLinux aparecem nesta lista."; textSize = 12f; setTextColor(muted); setPadding(0, 0, 0, dp(10)) }, full())
        setContentView(scroll)
        refreshApps()
    }

    private data class Program(val name: String, val detail: String?, val command: String, val args: List<String>)

    private fun refreshApps() {
        content.findViewWithTag<View>("app-list")?.let(content::removeView)
        val list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; tag = "app-list" }
        val programs = linkedMapOf<String, Program>()
        runCatching { UserApps.list(this) }.getOrDefault(emptyList()).forEach { app ->
            programs[app.name.lowercase()] = Program(app.name, app.detail, app.program, app.args)
        }
        val root = LinuxRuntime.rootDir(this)
        listOf("usr/share/applications", "usr/local/share/applications", "root/.local/share/applications")
            .map { File(root, it) }.filter { it.isDirectory }.forEach { dir ->
                dir.listFiles { file -> file.isFile && file.extension == "desktop" }?.forEach { file ->
                    val lines = runCatching { file.readLines() }.getOrDefault(emptyList())
                    val fields = lines.filter { !it.startsWith("#") }.mapNotNull { line ->
                        val i = line.indexOf('='); if (i <= 0) null else line.substring(0, i) to line.substring(i + 1)
                    }.toMap()
                    if (fields["Type"] != "Application" || fields["NoDisplay"] == "true" || fields["Hidden"] == "true") return@forEach
                    val title = fields["Name"]?.takeIf { it.isNotBlank() } ?: return@forEach
                    val exec = fields["Exec"]?.replace(Regex("%[fFuUdDnNickvm]"), "")?.trim().orEmpty()
                    val words = Regex("\"([^\"]*)\"|'([^']*)'|(\\S+)").findAll(exec)
                        .map { it.groupValues.drop(1).firstOrNull { part -> part.isNotEmpty() }.orEmpty() }.filter { it.isNotEmpty() }.toList()
                    if (words.isEmpty()) return@forEach
                    programs.putIfAbsent(title.lowercase(), Program(title, fields["Comment"], words.first(), words.drop(1)))
                }
            }
        if (programs.isEmpty()) {
            list.addView(TextView(this).apply { text = "Nenhum aplicativo encontrado ainda. Instale um pacote acima ou adicione aplicativos pelo desktop Linux."; textSize = 13f; setTextColor(muted); setPadding(dp(4), dp(8), dp(4), dp(8)) }, full())
        } else programs.values.sortedBy { it.name.lowercase() }.forEach { app ->
            val item = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; background = rounded(panel); setPadding(dp(13), dp(11), dp(13), dp(11)) }
            item.addView(TextView(this).apply { text = app.name; textSize = 15f; setTextColor(Color.WHITE); typeface = Typeface.DEFAULT_BOLD }, full())
            app.detail?.takeIf { it.isNotBlank() }?.let { detail -> item.addView(TextView(this).apply { text = detail; textSize = 11f; setTextColor(muted); maxLines = 2 }, full()) }
            item.addView(actionButton("Abrir programa") { launch(app.command, app.args) }, LinearLayout.LayoutParams(-1, dp(42)).apply { topMargin = dp(8) })
            list.addView(item, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(9) })
        }
        content.addView(list, LinearLayout.LayoutParams(-1, -2))
    }

    private fun installPackage(raw: String) {
        val name = raw.trim()
        if (!name.matches(Regex("[a-zA-Z0-9][a-zA-Z0-9+.-]{0,100}"))) {
            Toast.makeText(this, "Digite um nome de pacote APT válido.", Toast.LENGTH_LONG).show(); return
        }
        if (!LinuxRuntime.isInstalled(this)) {
            Toast.makeText(this, "Instale o ambiente Linux primeiro.", Toast.LENGTH_LONG).show(); return
        }
        if (installing || LinuxRuntimeInstaller.isBusy()) {
            Toast.makeText(this, "Aguarde a operação Linux atual terminar.", Toast.LENGTH_LONG).show(); return
        }
        installing = true
        val output = TextView(this).apply { text = "Preparando instalação de $name…"; textSize = 12f; setTextColor(muted); setPadding(dp(4), dp(10), dp(4), dp(10)) }
        content.addView(output, content.indexOfChild(content.findViewWithTag("app-list")).coerceAtLeast(0))
        Thread({
            val lines = StringBuilder()
            val code = runCatching {
                GuestCommand.run(this, listOf("/usr/bin/apt-get", "install", "-y", "--no-install-recommends", name),
                    fakeRoot = true, logName = "home-apt-install") { line ->
                    synchronized(lines) { if (lines.length < 12000) lines.append(line).append('\n') }
                    runOnUiThread { output.text = lines.toString().takeLast(3500) }
                }
            }.getOrElse { -1 }
            runOnUiThread {
                installing = false
                output.text = if (code == 0) "Instalação concluída: $name" else "A instalação falhou (código $code).\n${lines.toString().takeLast(1800)}"
                if (code == 0) {
                    Toast.makeText(this, "$name instalado.", Toast.LENGTH_LONG).show()
                    refreshApps()
                }
            }
        }, "ddlinux-apt-install").start()
    }

    private fun launch(program: String, args: List<String>) {
        if (SessionState.running) {
            Toast.makeText(this, "Encerre a sessão Linux atual antes de abrir outro programa.", Toast.LENGTH_LONG).show(); return
        }
        startActivity(Intent(this, SessionActivity::class.java)
            .putExtra(SessionService.EXTRA_MODE, SessionService.MODE_RUN)
            .putExtra(SessionService.EXTRA_PROGRAM, program)
            .putExtra(SessionService.EXTRA_PROGRAM_ARGS, args.toTypedArray())
            .putExtra(SessionActivity.EXTRA_RETURN_HOME, true))
    }

    private fun actionButton(label: String, action: () -> Unit) = TextView(this).apply {
        text = label; textSize = 14f; gravity = Gravity.CENTER; setTextColor(Color.WHITE)
        background = rounded(Color.rgb(53, 78, 119)); isClickable = true; isFocusable = true; setOnClickListener { action() }
    }
    private fun full() = LinearLayout.LayoutParams(-1, -2)
}
