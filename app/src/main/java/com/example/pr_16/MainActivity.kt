package com.example.pr_16

import androidx.appcompat.app.AppCompatActivity
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var etText: EditText
    private lateinit var tvOut: TextView
    private lateinit var btnSave: Button
    private lateinit var btnLoad: Button

    private val SAVED_TEXT = "saved_text"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etText = findViewById(R.id.etText)
        tvOut = findViewById(R.id.tvOut)
        btnSave = findViewById(R.id.btnSave)
        btnLoad = findViewById(R.id.btnLoad)

        btnSave.setOnClickListener { saveText() }
        btnLoad.setOnClickListener { loadText() }

        loadText() // автоматическая загрузка при запуске
    }

    private fun saveText() {
        val prefs = getPreferences(MODE_PRIVATE)
        val editor = prefs.edit()
        editor.putString(SAVED_TEXT, etText.text.toString())
        editor.apply()

        Toast.makeText(this, "Text saved", Toast.LENGTH_SHORT).show()
    }

    private fun loadText() {
        val prefs = getPreferences(MODE_PRIVATE)
        val savedText = prefs.getString(SAVED_TEXT, "")
        tvOut.text = savedText

        Toast.makeText(this, "Text loaded", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        saveText() // автоматическое сохранение при закрытии
    }
}