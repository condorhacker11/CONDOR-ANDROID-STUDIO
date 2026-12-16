
package com.condor.androidstudio

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import java.io.File

class MainActivity : Activity() {

    private val backgroundColor = Color.rgb(12, 17, 35)
    private val accentColor = Color.rgb(0, 190, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHomeScreen()
    }

    private fun showHomeScreen() {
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

        addSection(content, "CREA", "＋ Nuovo progetto") {
            showNewProject()
        }

        addSection(content, "SVILUPPO", "⌨ Editor di codice") {
            showMessage("Prima crea un progetto.")
        }

        addSection(content, "PROGETTI", "▣ I miei progetti") {
            showMessage("Progetti salvati nella memoria dell'app.")
        }

        addSection(content, "COMPILAZIONE", "⚙ Generatore APK") {
            showMessage("La compilazione APK sarà collegata a GitHub.")
        }

        addSection(content, "STRUMENTI", "▤ Gestione file") {
            showMessage("Gestione file in sviluppo.")
        }

        addSection(content, "SISTEMA", "⚙ Impostazioni") {
            showMessage("Impostazioni in sviluppo.")
        }

        val footer = TextView(this)
        footer.text = "CONDORPROF • VERSIONE 1.1"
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

        val dialog = AlertDialog.Builder(this)
            .setTitle("NUOVO PROGETTO")
            .setView(form)
            .setNegativeButton("ANNULLA", null)
            .setPositiveButton("CREA PROGETTO", null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener {
                    val name = nameInput.text.toString().trim()

                    if (name.isEmpty()) {
                        nameInput.error = "Inserisci il nome"
                        return@setOnClickListener
                    }

                    val language =
                        if (languages.checkedRadioButtonId == 1)
                            "Kotlin"
                        else
                            "Java"

                    dialog.dismiss()
                    openCodeEditor(name, language)
                }
        }

        dialog.show()
    }

    private fun openCodeEditor(
        projectName: String,
        language: String
    ) {
        val fileName =
            if (language == "Kotlin")
                "MainActivity.kt"
            else
                "MainActivity.java"

        val starterCode = if (language == "Kotlin") {
            """
package com.example.myfirstapp

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val message = TextView(this)
        message.text = "Ciao da $projectName!"
        message.textSize = 26f
        message.setTextColor(Color.BLACK)
        message.gravity = Gravity.CENTER

        setContentView(message)
    }
}
            """.trimIndent()
        } else {
            """
package com.example.myfirstapp;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView message = new TextView(this);
        message.setText("Ciao da $projectName!");
        message.setTextSize(26f);
        message.setTextColor(Color.BLACK);
        message.setGravity(Gravity.CENTER);

        setContentView(message);
    }
}
            """.trimIndent()
        }

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(16, 20, 16, 16)
        root.setBackgroundColor(backgroundColor)

        val heading = TextView(this)
        heading.text = "$projectName • $fileName"
        heading.textSize = 18f
        heading.setTextColor(Color.WHITE)
        heading.setPadding(0, 0, 0, 12)
        root.addView(heading)

        val codeEditor = EditText(this)
        codeEditor.setText(starterCode)
        codeEditor.setTextColor(Color.rgb(220, 235, 255))
        codeEditor.setBackgroundColor(Color.rgb(20, 27, 45))
        codeEditor.setTextSize(13f)
        codeEditor.typeface =
            android.graphics.Typeface.MONOSPACE
        codeEditor.gravity = Gravity.TOP or Gravity.START
        codeEditor.setPadding(12, 12, 12, 12)
        codeEditor.minLines = 18
        codeEditor.setHorizontallyScrolling(true)

        root.addView(
            codeEditor,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        val saveButton = Button(this)
        saveButton.text = "SALVA FILE DEL PROGETTO"
        root.addView(saveButton)

        val backButton = Button(this)
        backButton.text = "TORNA ALLA HOME"
        root.addView(backButton)

        saveButton.setOnClickListener {
            try {
                val safeName = projectName.replace(
                    Regex("[^A-Za-z0-9_-]"),
                    "_"
                )

                val projectFolder = File(
                    filesDir,
                    "condor_projects/$safeName"
                )

                if (!projectFolder.exists() &&
                    !projectFolder.mkdirs()
                ) {
                    throw IllegalStateException(
                        "Impossibile creare la cartella"
                    )
                }

                val sourceFile = File(
                    projectFolder,
                    fileName
                )

                sourceFile.writeText(
                    codeEditor.text.toString()
                )

                showMessage("File salvato: $fileName")

            } catch (error: Exception) {
                showMessage(
                    "Errore: ${error.message}"
                )
            }
        }

        backButton.setOnClickListener {
            showHomeScreen()
        }

        setContentView(root)
    }

    private fun showMessage(message: String) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_LONG
        ).show()
    }
}
