
package com.dominoai.app

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(12, 24, 21)
    private val gold = Color.rgb(230, 184, 75)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun showHome() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 30, 28, 30)
            setBackgroundColor(bg)
        }

        val title = TextView(this).apply {
            text = "♛ DOMINO AI"
            textSize = 34f
            setTextColor(gold)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "OFFLINE • NIGHTMARE EDITION"
            textSize = 13f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(subtitle)

        addMenuButton(layout, "PLAY VS AI") {
            Toast.makeText(
                this, "Mode Bot sedang dikembangkan",
                Toast.LENGTH_SHORT
            ).show()
        }

        addMenuButton(layout, "AI ADVISOR") {
            startActivity(Intent(this, AdvisorActivity::class.java))
        }

        addMenuButton(layout, "PENGATURAN") {
            Toast.makeText(
                this, "Pengaturan segera hadir",
                Toast.LENGTH_SHORT
            ).show()
        }

        setContentView(layout)
    }

    private fun addMenuButton(
        layout: LinearLayout,
        label: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = label
            textSize = 16f
            setTextColor(Color.BLACK)
            setBackgroundColor(gold)
            setOnClickListener { action() }
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 60
        )
        params.setMargins(0, 18, 0, 0)
        layout.addView(button, params)
    }
}
