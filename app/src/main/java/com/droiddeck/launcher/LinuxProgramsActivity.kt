package com.droiddeck.launcher

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.Environment
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import com.droiddeck.launcher.files.InAppFilePicker
import com.droiddeck.launcher.runtime.LinuxRuntime
import com.droiddeck.launcher.runtime.UserApps
import com.droiddeck.launcher.session.SessionService
import com.droiddeck.launcher.session.SessionState
import java.io.File

class LinuxProgramsActivity : Activity() {
    private val bg = Color.rgb(16, 17, 22)
    private val panel = Color.rgb(36, 38, 48)
    private val blue = Color.rgb(138, 180, 255)
    private val muted = Color.rgb(183, 187, 197)
    private lateinit var content: LinearLayout
    private var importing = false
    private var waitingForStorageAccess = false
    private var progress: TextView? = null
    private val pickAppImage = 4107

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private fun rounded(color: Int) = GradientDrawable().apply { setColor(color); cornerRadius = dp(16).toFloat() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(18), dp(20), dp(18), dp(24)); setBackgroundColor(bg) }
        val scroll = ScrollView(this).apply { isFillViewport = true; addView(content) }
        content.addView(TextView(this).apply { text = "Programas Linux"; textSize = 25f; setTextColor(Color.WHITE); typeface = Typeface.DEFAULT_BOLD }, full())
        content.addView(TextView(this).apply { text = "Escolha um arquivo .AppImage do seu armazenamento para adicionar ao Linux."; textSize = 13f; setTextColor(muted); setPadding(0, dp(5), 0, dp(18)) }, full())

        val addCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; background = rounded(panel); setPadding(dp(14), dp(14), dp(14), dp(14))
            isClickable = true; isFocusable = true; setOnClickListener { chooseAppImage() }
        }
        addCard.addView(TextView(this).apply { text = "＋"; textSize = 25f; setTextColor(blue) }, full())
        addCard.addView(TextView(this).apply { text = "Adicionar arquivo AppImage"; textSize = 17f; setTextColor(Color.WHITE); typeface = Typeface.DEFAULT_BOLD; setPadding(0, dp(5), 0, dp(4)) }, full())
        addCard.addView(TextView(this).apply { text = "Ex.: Linux-aarch64.AppImage · Procurar em Downloads"; textSize = 12f; setTextColor(muted) }, full())
        content.addView(addCard, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(14) })

        progress = TextView(this).apply { textSize = 12f; setTextColor(muted); visibility = View.GONE; setPadding(dp(4), dp(8), dp(4), dp(12)) }
        content.addView(progress, full())
        content.addView(TextView(this).apply { text = "Seus programas"; textSize = 18f; setTextColor(Color.WHITE); typeface = Typeface.DEFAULT_BOLD; setPadding(0, 0, 0, dp(8)) }, full())
        content.addView(TextView(this).apply { text = "Toque em Abrir para iniciar um aplicativo sem entrar primeiro no desktop."; textSize = 12f; setTextColor(muted); setPadding(0, 0, 0, dp(10)) }, full())
        setContentView(scroll)
        refreshApps()
    }

    private fun chooseAppImage() {
        if (!LinuxRuntime.isInstalled(this)) {
            Toast.makeText(this, "Instale e prepare o ambiente Linux primeiro.", Toast.LENGTH_LONG).show(); return
        }
        if (importing) return
        if (com.droiddeck.launcher.files.AllFilesAccess.missing()) {
            waitingForStorageAccess = true
            Toast.makeText(this, "Permita o acesso a todos os arquivos para visualizar os AppImages em Downloads.", Toast.LENGTH_LONG).show()
            com.droiddeck.launcher.files.AllFilesAccess.open(this)
            return
        }
        openAppImagePicker()
    }

    private fun openAppImagePicker() {
        val downloads = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).path
        if (!File(downloads).isDirectory || !File(downloads).canRead()) {
            Toast.makeText(this, "Não foi possível acessar Downloads. Verifique a permissão de arquivos.", Toast.LENGTH_LONG).show()
            return
        }
        startActivityForResult(InAppFilePicker.buildIntent(this, listOf("appimage"), "Escolher arquivo AppImage", downloads), pickAppImage)
    }

    override fun onResume() {
        super.onResume()
        if (waitingForStorageAccess && !com.droiddeck.launcher.files.AllFilesAccess.missing()) {
            waitingForStorageAccess = false
            openAppImagePicker()
        }
    }

    @Deprecated("Legacy result callback used by the app's in-app file picker")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == pickAppImage && resultCode == Activity.RESULT_OK) {
            InAppFilePicker.pickedFile(data)?.let(::importAppImage)
        }
    }

    private fun importAppImage(file: File) {
        if (!file.isFile || !file.name.endsWith(".appimage", ignoreCase = true)) {
            Toast.makeText(this, "Escolha um arquivo .AppImage válido.", Toast.LENGTH_LONG).show(); return
        }
        if (importing) return
        importing = true
        progress?.visibility = View.VISIBLE
        progress?.text = "Preparando ${file.name}…"
        Thread({
            val error = runCatching {
                UserApps.add(this, UserApps.Request(UserApps.Source.AppImage(file), null, null)) { message, _ ->
                    runOnUiThread { progress?.text = message }
                }
            }.getOrElse { it.message ?: "Falha ao importar o AppImage." }
            runOnUiThread {
                importing = false
                if (error == null) {
                    progress?.text = "${file.name} foi adicionado ao ddLinux."
                    Toast.makeText(this, "Aplicativo adicionado.", Toast.LENGTH_LONG).show()
                    refreshApps()
                } else {
                    progress?.text = error
                    Toast.makeText(this, error, Toast.LENGTH_LONG).show()
                }
            }
        }, "ddlinux-appimage-import").start()
    }

    private fun refreshApps() {
        content.findViewWithTag<View>("app-list")?.let(content::removeView)
        val list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; tag = "app-list" }
        val apps = runCatching { UserApps.list(this) }.getOrDefault(emptyList())
        if (apps.isEmpty()) {
            list.addView(TextView(this).apply { text = "Nenhum programa adicionado ainda."; textSize = 13f; setTextColor(muted); setPadding(dp(4), dp(8), dp(4), dp(8)) }, full())
        } else apps.forEach { app ->
            val item = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; background = rounded(panel); setPadding(dp(13), dp(11), dp(13), dp(11)) }
            item.addView(TextView(this).apply { text = app.name; textSize = 15f; setTextColor(Color.WHITE); typeface = Typeface.DEFAULT_BOLD }, full())
            app.detail?.takeIf { it.isNotBlank() }?.let { detail -> item.addView(TextView(this).apply { text = detail; textSize = 11f; setTextColor(muted); maxLines = 2 }, full()) }
            item.addView(actionButton("Abrir programa") { launch(app.program, app.args) }, LinearLayout.LayoutParams(-1, dp(42)).apply { topMargin = dp(8) })
            list.addView(item, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(9) })
        }
        content.addView(list, LinearLayout.LayoutParams(-1, -2))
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
