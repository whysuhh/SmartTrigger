package com.smarttrigger.app

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup

class MainActivity : Activity() {
    private val bg = Color.rgb(15, 18, 27)
    private val panel = Color.rgb(27, 34, 48)
    private val accent = Color.rgb(67, 230, 176)
    private val muted = Color.rgb(165, 178, 197)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        window.decorView.setBackgroundColor(bg)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 32, 24, 24)
            setBackgroundColor(bg)
        }

        val title = TextView(this).apply {
            text = "◎  SMART TRIGGER"
            textSize = 25f
            setTextColor(accent)
            gravity = Gravity.CENTER_VERTICAL
        }
        root.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "ANDROID TOOLKIT  •  VERSION 1.0"
            textSize = 12f
            setTextColor(muted)
            setPadding(0, 8, 0, 28)
        }
        root.addView(subtitle, matchWrap())

        val status = TextView(this).apply {
            text = "ПРИЛОЖЕНИЕ ГОТОВО"
            textSize = 19f
            setTextColor(accent)
            setPadding(18, 22, 18, 22)
            setBackgroundColor(panel)
        }
        root.addView(status, matchWrap())

        val info = TextView(this).apply {
            text = "Первая сборка содержит интерфейс и проверку разрешения плавающего окна. " +
                "Распознавание изображений будет добавлено отдельным этапом. " +
                "Приложение не нажимает игровые кнопки и не управляет стрельбой."
            textSize = 14f
            setTextColor(muted)
            setPadding(4, 22, 4, 22)
        }
        root.addView(info, matchWrap())

        val overlayButton = Button(this).apply {
            text = "НАСТРОИТЬ ПЛАВАЮЩЕЕ ОКНО"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                } else {
                    status.text = "РАЗРЕШЕНИЕ ПЛАВАЮЩЕГО ОКНА ВКЛЮЧЕНО"
                }
            }
        }
        root.addView(overlayButton, matchWrap())

        val note = TextView(this).apply {
            text = "Следующий этап: тестовая плавающая панель и безопасное распознавание объектов на тестовых изображениях."
            textSize = 12f
            setTextColor(muted)
            setPadding(4, 22, 4, 0)
        }
        root.addView(note, matchWrap())

        setContentView(root)
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )
}
