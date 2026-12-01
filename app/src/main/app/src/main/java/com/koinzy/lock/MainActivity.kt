package com.koinzy.lock

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)
        layout.setBackgroundColor(Color.rgb(15, 15, 20))

        val title = TextView(this)
        title.text = "KOINZY LOCK"
        title.textSize = 30f
        title.setTextColor(Color.rgb(255, 190, 50))
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Keamanan aplikasi Anda"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.WHITE)
        subtitle.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "PENGATURAN KEAMANAN"

        button.setOnClickListener {
            Toast.makeText(
                this,
                "Pengaturan keamanan segera hadir",
                Toast.LENGTH_SHORT
            ).show()
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(button)

        setContentView(layout)
    }
}
