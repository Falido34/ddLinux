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
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import com.droiddeck.launcher.session.SessionService

class LinuxOnlyActivity : Activity() {
    private val bg = Color.rgb(16, 17, 22)
    private val panel = Color.rgb(36, 38, 48)
    private val blue = Color.rgb(138, 180, 255)
    private val muted = Color.rgb(183, 187, 197)

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private fun rounded(color: Int, radius: Int = 18): GradientDrawable =
        GradientDrawable().apply { setColor(color); cornerRadius = dp(radius).toFloat() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        window.decorView.systemUiVisibility = 0

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(22), dp(20), dp(24))
            setBackgroundColor(bg)
        }
        val scroll = ScrollView(this).apply { isFillViewport = true; addView(page) }

        page.addView(TextView(this).apply {
            text = "ddLinux"; textSize = 30f; setTextColor(Color.WHITE)
            typeface = Typeface.create("sans-serif", Typeface.BOLD); gravity = Gravity.CENTER
        }, match(-2))
        page.addView(TextView(this).apply {
            text = "Seu ambiente Linux no Android"; textSize = 14f
            setTextColor(muted); gravity = Gravity.CENTER
            setPadding(0, dp(5), 0, dp(14))
        }, match(-2))
        val arch = if (android.os.Build.SUPPORTED_ABIS.any { it == "arm64-v8a" }) "Linux ARM64" else "Linux • ${android.os.Build.SUPPORTED_ABIS.firstOrNull() ?: "ABI desconhecida"}"
        val status = TextView(this).apply {
            text = "●  $arch"; textSize = 12f; setTextColor(Color.rgb(135, 220, 160))
            gravity = Gravity.CENTER; background = rounded(Color.rgb(31, 55, 43), 30)
            setPadding(dp(16), dp(8), dp(16), dp(8))
        }
        page.addView(status, LinearLayout.LayoutParams(-2, -2).apply { gravity = Gravity.CENTER; bottomMargin = dp(22) })

        val start = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; background = rounded(panel, 18)
            setPadding(dp(18), dp(18), dp(18), dp(18)); isClickable = true; isFocusable = true
            setOnClickListener { launchDesktop() }
        }
        start.addView(TextView(this).apply { text = "▣"; textSize = 27f; setTextColor(blue) }, match(-2))
        start.addView(TextView(this).apply {
            text = "Iniciar Desktop Linux"; textSize = 18f; setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD; setPadding(0, dp(7), 0, dp(4))
        }, match(-2))
        start.addView(TextView(this).apply {
            text = "Abra o ambiente gráfico completo"; textSize = 12f; setTextColor(muted)
        }, match(-2))
        page.addView(start, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(12) })

        // Keep only actions that are independently implemented in ddLinux.
        // Terminal, apps, package management and desktop settings are available
        // inside the Linux desktop and should not be presented as fake shortcuts.
        val rows = listOf(
            listOf(Card("▤", "Arquivos", "Pastas e documentos") { openFiles() },
                   Card("◉", "Sistema", "CPU, RAM e arquitetura") { showSystemInfo() })
        )
        rows.forEach { row ->
            val line = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            row.forEachIndexed { index, item ->
                val card = LinearLayout(this).apply {
                    orientation = LinearLayout.VERTICAL; background = rounded(panel, 16)
                    setPadding(dp(14), dp(14), dp(12), dp(14))
                    isClickable = true; isFocusable = true
                    foreground = android.util.TypedValue().let {
                        val out = android.util.TypedValue()
                        theme.resolveAttribute(android.R.attr.selectableItemBackground, out, true)
                        if (out.resourceId != 0) getDrawable(out.resourceId) else null
                    }
                    setOnClickListener { item.action() }
                }
                card.addView(TextView(this).apply {
                    text = item.icon; textSize = 24f; setTextColor(blue)
                }, match(-2))
                card.addView(TextView(this).apply {
                    text = item.title; textSize = 14f; setTextColor(Color.WHITE)
                    typeface = Typeface.DEFAULT_BOLD; setPadding(0, dp(9), 0, dp(4))
                }, match(-2))
                card.addView(TextView(this).apply {
                    text = item.subtitle; textSize = 11f; setTextColor(muted)
                }, match(-2))
                line.addView(card, LinearLayout.LayoutParams(0, dp(116), 1f).apply {
                    if (index == 0) rightMargin = dp(7) else leftMargin = dp(7)
                })
            }
            page.addView(line, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(12) })
        }
        val programs = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; background = rounded(panel, 16)
            setPadding(dp(14), dp(14), dp(12), dp(14)); isClickable = true; isFocusable = true
            setOnClickListener { openPrograms() }
        }
        programs.addView(TextView(this).apply { text = "＋"; textSize = 24f; setTextColor(blue) }, match(-2))
        programs.addView(TextView(this).apply {
            text = "Programas Linux"; textSize = 16f; setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD; setPadding(0, dp(7), 0, dp(4))
        }, match(-2))
        programs.addView(TextView(this).apply {
            text = "Instale aplicativos e abra seus programas"; textSize = 12f; setTextColor(muted)
        }, match(-2))
        page.addView(programs, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(12) })
        setContentView(scroll)
    }

    private data class Card(val icon: String, val title: String, val subtitle: String, val action: () -> Unit)
    private fun match(height: Int) = LinearLayout.LayoutParams(-1, height)
    private fun openPrograms() {
        startActivity(Intent(this, LinuxProgramsActivity::class.java))
    }
    private fun openFiles() {
        startActivity(Intent(this, com.droiddeck.launcher.files.FileManagerActivity::class.java))
    }
    private fun launchDesktop() {
        startActivity(Intent(this, SessionActivity::class.java)
            .putExtra(SessionService.EXTRA_MODE, SessionService.MODE_DESKTOP))
    }
    private fun showSystemInfo() {
        val memory = getSystemService(ACTIVITY_SERVICE) as android.app.ActivityManager
        val info = android.app.ActivityManager.MemoryInfo().also { memory.getMemoryInfo(it) }
        val total = info.totalMem / (1024L * 1024L)
        val available = info.availMem / (1024L * 1024L)
        val abi = android.os.Build.SUPPORTED_ABIS.joinToString()
        AlertDialog.Builder(this).setTitle("Informações do sistema")
            .setMessage("Dispositivo: ${android.os.Build.MODEL}\nAndroid: ${android.os.Build.VERSION.RELEASE} (SDK ${android.os.Build.VERSION.SDK_INT})\nArquitetura: $abi\nMemória total: $total MB\nMemória disponível: $available MB")
            .setPositiveButton("Fechar", null).show()
    }
}
