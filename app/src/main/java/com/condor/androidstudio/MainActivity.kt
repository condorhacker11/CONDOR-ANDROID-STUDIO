
package com.condor.androidstudio

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView

class MainActivity : Activity() {

    private val backgroundColor = Color.rgb(12, 17, 35)
    private val accentColor = Color.rgb(0, 190, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(24, 35, 24, 24)
        root.setBackgroundColor(backgroundColor)

        val scroll = ScrollView(this)
        val content = LinearLayout(this)
        content.orientation = LinearLayout.VERTICAL

        val title = TextView(this)
        title.text = "CONDOR ANDROID STUDIO"
        title.textSize = 25f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER
        title.setPadding(0, 20, 0, 10)
        content.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "IL TUO LABORATORIO ANDROID"
        subtitle.textSize = 13f
        subtitle.setTextColor(accentColor)
        subtitle.gravity = Gravity.CENTER
        subtitle.setPadding(0, 0, 0, 30)
        content.addView(subtitle)

        addSection(content, "CREA", "＋  Nuovo progetto")
        addSection(content, "SVILUPPO", "⌨  Editor di codice")
        addSection(content, "PROGETTI", "▣  I miei progetti")
        addSection(content, "COMPILAZIONE", "⚙  Generatore APK")
        addSection(content, "STRUMENTI", "▤  Gestione file")
        addSection(content, "SISTEMA", "⚙  Impostazioni")

        val footer = TextView(this)
        footer.text = "CONDORPROF  •  VERSIONE 1.0"
        footer.textSize = 11f
        footer.setTextColor(Color.LTGRAY)
        footer.gravity = Gravity.CENTER
        footer.setPadding(0, 35, 0, 20)
        content.addView(footer)

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun addSection(
        parent: LinearLayout,
        heading: String,
        label: String
    ) {
        val section = TextView(this)
        section.text = "$heading\n$label"
        section.textSize = 17f
        section.setTextColor(Color.WHITE)
        section.setPadding(20, 20, 20, 20)
        section.setBackgroundColor(Color.rgb(28, 40, 65))

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 0, 0, 14)
        parent.addView(section, params)
    }
}
