package com.droiddeck.launcher

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import com.droiddeck.launcher.session.SessionService

class LinuxOnlyActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 48, 32, 48)
        }
        val title = TextView(this).apply {
            text = "ddLinux"
            textSize = 32f
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "Ambiente Linux completo no Android"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 28)
        }
        val start = Button(this).apply {
            text = "Iniciar desktop Linux"
            setOnClickListener {
                startActivity(Intent(this@LinuxOnlyActivity, SessionActivity::class.java)
                    .putExtra(SessionService.EXTRA_MODE, SessionService.MODE_DESKTOP))
            }
        }
        val files = Button(this).apply {
            text = "Arquivos do Linux"
            setOnClickListener {
                startActivity(Intent(this@LinuxOnlyActivity, com.droiddeck.launcher.files.FileManagerActivity::class.java))
            }
        }
        page.addView(title, LinearLayout.LayoutParams(-1, -2))
        page.addView(subtitle, LinearLayout.LayoutParams(-1, -2))
        page.addView(start, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = 12 })
        page.addView(files, LinearLayout.LayoutParams(-1, -2))
        setContentView(page)
    }
}
