
package com.condor.androidstudio

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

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
        content.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "IL TUO LABORATORIO ANDROID"
        subtitle.textSize = 13f
        subtitle.setTextColor(accentColor)
        subtitle.gravity = Gravity.CENTER
        subtitle.setPadding(0, 10, 0, 30)
        content.addView(subtitle)

        addSection(content, "CREA", "＋  Nuovo progetto") {
            showNewProject()
        }

        addSection(content, "SVILUPPO", "⌨  Editor di codice") {
            showMessage("Editor di codice: in sviluppo")
        }

        addSection(content, "PROGETTI", "▣  I miei progetti") {
            showMessage("Gestione progetti: in sviluppo")
        }

        addSection(content, "COMPILAZIONE", "⚙  Generatore APK") {
            showMessage("Generatore APK: in sviluppo")
        }

        addSection(content, "STRUMENTI", "▤  Gestione file") {
            showMessage("Gestione file: in sviluppo")
        }

        addSection(content, "SISTEMA", "⚙  Impostazioni") {
            showMessage("Impostazioni: in sviluppo")
        }

        val footer = TextView(this)
        footer.text = "CONDORPROF • VERSIONE 1.0"
        footer.textSize = 11f
        footer.setTextColor(Color.LTGRAY)
        footer.gravity = Gravity.CENTER
        footer.setPadding(0, 30, 0, 20)
        content.addView(footer)

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun addSection(
        parent: LinearLayout,
        heading: String,
        label: String,
        action: () -> Unit
    ) {
        val section = TextView(this)
        section.text = "$heading\n$label"
        section.textSize = 17f
        section.setTextColor(Color.WHITE)
        section.setPadding(20, 22, 20, 22)
        section.setBackgroundColor(Color.rgb(28, 40, 65))
        section.isClickable = true
        section.isFocusable = true
        section.setOnClickListener { action() }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 0, 0, 14)
        parent.addView(section, params)
    }

    private fun showNewProject() {
        val form = LinearLayout(this)
        form.orientation = LinearLayout.VERTICAL
        form.setPadding(30, 20, 30, 10)

        val nameInput = EditText(this)
        nameInput.hint = "Nome del progetto"
        form.addView(nameInput)

        val languageTitle = TextView(this)
        languageTitle.text = "Scegli il linguaggio:"
        languageTitle.setPadding(0, 20, 0, 10)
        form.addView(languageTitle)

        val languages = RadioGroup(this)
        val kotlin = RadioButton(this)
        kotlin.text = "Kotlin"
        kotlin.id = 1
        val java = RadioButton(this)
        java.text = "Java"
        java.id = 2

        languages.addView(kotlin)
        languages.addView(java)
        languages.check(1)
        form.addView(languages)

        AlertDialog.Builder(this)
            .setTitle("NUOVO PROGETTO")
            .setView(form)
            .setNegativeButton("ANNULLA", null)
            .setPositiveButton("CREA PROGETTO") { _, _ ->
                val name = nameInput.text.toString().trim { it.isWhitespace() }
                val language = if (languages.checkedRadioButtonId == 1) {
                    "Kotlin"
                } else {
                    "Java"
                }

                if (name.isEmpty()) {
                    showMessage("Inserisci il nome del progetto")
                } else {
                    showMessage("$name creato con $language")
                }
            }
            .show()
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
