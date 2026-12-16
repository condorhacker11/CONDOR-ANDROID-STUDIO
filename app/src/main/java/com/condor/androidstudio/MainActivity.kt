package com.condor.androidstudio

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(35, 60, 35, 35)
        layout.setBackgroundColor(Color.rgb(12, 17, 35))

        val title = TextView(this)
        title.text = "CONDOR ANDROID STUDIO"
        title.textSize = 27f
        title.setTextColor(Color.WHITE)

        val subtitle = TextView(this)
        subtitle.text = "Il tuo laboratorio Android"
        subtitle.textSize = 17f
        subtitle.setTextColor(Color.LTGRAY)

        layout.addView(title)
        layout.addView(subtitle)

        setContentView(layout)
    }
}
