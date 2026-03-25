package com.example.todoapp_gnezdilov

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddTaskActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        val etTitle = findViewById<EditText>(R.id.etTaskTitle)
        val etDesc = findViewById<EditText>(R.id.etTaskDesc)
        val rgDiff = findViewById<RadioGroup>(R.id.rgDifficulty)

        findViewById<Button>(R.id.btnCancel).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            val title = etTitle.text.toString()
            if (title.isBlank()) {
                etTitle.error = "Введите название"
                return@setOnClickListener
            }
            val diff = when (rgDiff.checkedRadioButtonId) {
                R.id.rbEasy -> "Легкая"
                R.id.rbHard -> "Сложная"
                else -> "Средняя"
            }
            val res = Intent().apply {
                putExtra("title", title)
                putExtra("desc", etDesc.text.toString())
                putExtra("diff", diff)
            }
            setResult(RESULT_OK, res)
            finish()
        }
    }
}