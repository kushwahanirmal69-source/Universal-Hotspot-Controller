package com.universal.hotspot

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(35, 50, 35, 35)

        val title = TextView(this)
        title.text = "Universal Hotspot Controller"
        title.textSize = 23f

        val status = TextView(this)
        status.text = "Telegram Controller Ready"
        status.textSize = 17f

        val button = Button(this)
        button.text = "Open Hotspot Settings"

        button.setOnClickListener {
            startActivity(
                Intent(Settings.ACTION_WIRELESS_SETTINGS)
            )
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }
}
