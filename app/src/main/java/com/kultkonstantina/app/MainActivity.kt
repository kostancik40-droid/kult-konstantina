package com.kultkonstantina.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val bg = Color.rgb(10, 7, 20)
    private val purple = Color.rgb(137, 67, 255)
    private val gold = Color.rgb(255, 207, 112)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        showMenu()
    }

    private fun gradient(vararg colors: Int, radius: Float = 28f): GradientDrawable =
        GradientDrawable(GradientDrawable.Orientation.TL_BR, colors).apply {
            cornerRadius = radius
            setStroke(1, Color.argb(90, 190, 130, 255))
        }

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            if (bold) typeface = Typeface.create("sans-serif", Typeface.BOLD)
            setPadding(22, 12, 22, 12)
        }

    private fun root(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        gravity = Gravity.CENTER
        setPadding(26, 30, 26, 30)
        background = GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            intArrayOf(Color.rgb(8, 6, 17), Color.rgb(29, 10, 55), Color.rgb(8, 6, 17))
        )
    }

    private fun addButton(parent: LinearLayout, label: String, action: () -> Unit) {
        val button = TextView(this).apply {
            text = label
            textSize = 18f
            typeface = Typeface.create("sans-serif-medium", Typeface.BOLD)
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(20, 21, 20, 21)
            background = gradient(Color.rgb(48, 20, 83), Color.rgb(28, 14, 48))
            elevation = 8f
            isClickable = true
            isFocusable = true
            setOnClickListener { action() }
        }
        val lp = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = 16 }
        parent.addView(button, lp)
    }

    private fun showMenu() {
        val layout = root()
        layout.addView(text("✦  ВЕЛИЧИЕ НАЧИНАЕТСЯ ЗДЕСЬ  ✦", 11f, gold, true))
        layout.addView(text("Культ Константина", 32f, Color.WHITE, true))
        layout.addView(text("Выбери свой путь", 16f, Color.rgb(194, 170, 220)))
        val spacer = View(this)
        layout.addView(spacer, LinearLayout.LayoutParams(1, 34))
        addButton(layout, "Похвалить Константина") {
            showResult("Ты похвалил Константина.", "Константин доволен. Так и должно быть.", "✦")
        }
        addButton(layout, "Похвалить Глеба") {
            showResult("Глеба не заслужил.", "Некоторые решения не требуют объяснений.", "☾")
        }
        addButton(layout, "Пойти нахуй") {
            showResult("Иди нахуй.", "Дверь там. Не забудь закрыть за собой.", "↗")
        }
        layout.addView(text("ОРДЕН ВЫСШЕЙ ПОХВАЛЫ", 10f, Color.rgb(133, 103, 167), true))
        setContentView(layout)
    }

    private fun showResult(title: String, subtitle: String, symbol: String) {
        val layout = root()
        layout.addView(text(symbol, 64f, gold, true))
        layout.addView(text(title, 27f, Color.WHITE, true))
        layout.addView(text(subtitle, 16f, Color.rgb(205, 185, 225)))
        val gap = View(this)
        layout.addView(gap, LinearLayout.LayoutParams(1, 36))
        addButton(layout, "Вернуться в главное меню") { showMenu() }
        setContentView(layout)
    }
}
