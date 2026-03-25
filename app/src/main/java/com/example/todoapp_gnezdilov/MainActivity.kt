package com.example.todoapp_gnezdilov

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var vm: TaskViewModel
    private lateinit var adapter: TaskAdapter

    private var allTasks = listOf<Task>()
    private var currentFilter = "Все"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Установка текущей даты
        val tvDate = findViewById<TextView>(R.id.tvDate)
        val sdf = SimpleDateFormat("EEE, d MMM, yyyy'г'", Locale("ru"))
        tvDate.text = sdf.format(Date())

        vm = ViewModelProvider(this)[TaskViewModel::class.java]
        val rv = findViewById<RecyclerView>(R.id.recyclerView)
        rv.layoutManager = LinearLayoutManager(this)

        adapter = TaskAdapter(emptyList(),
            onChecked = { task, isChecked -> vm.toggleTask(task, isChecked) },
            onDelete = { task -> showDeleteDialog(task) }
        )
        rv.adapter = adapter

        // 2. Наблюдение за данными и обновление статистики
        vm.tasks.observe(this) { list ->
            allTasks = list
            updateStats(list)
            applyFilter() // Применяем текущий фильтр при изменении данных
        }

        // 3. Кнопки фильтрации
        findViewById<Button>(R.id.btnFilterAll).setOnClickListener {
            currentFilter = "Все"; applyFilter()
        }
        findViewById<Button>(R.id.btnFilterActive).setOnClickListener {
            currentFilter = "Активные"; applyFilter()
        }
        findViewById<Button>(R.id.btnFilterDone).setOnClickListener {
            currentFilter = "Выполненные"; applyFilter()
        }

        findViewById<FloatingActionButton>(R.id.fabAddTask).setOnClickListener {
            startActivityForResult(Intent(this, AddTaskActivity::class.java), 1)
        }
    }

    // Функция обновления текстовых полей статистики
    private fun updateStats(list: List<Task>) {
        val activeCount = list.count { !it.isCompleted }
        val doneCount = list.count { it.isCompleted }

        findViewById<TextView>(R.id.tvActiveCount).text = activeCount.toString()
        findViewById<TextView>(R.id.tvDoneCount).text = doneCount.toString()
    }

    // Функция фильтрации списка
    private fun applyFilter() {
        val filteredList = when (currentFilter) {
            "Активные" -> allTasks.filter { !it.isCompleted }
            "Выполненные" -> allTasks.filter { it.isCompleted }
            else -> allTasks
        }
        adapter.update(filteredList)
    }

    private fun showDeleteDialog(task: Task) {
        AlertDialog.Builder(this)
            .setTitle("Удаление")
            .setMessage("Удалить задачу ${task.title}?")
            .setPositiveButton("Да") { _, _ -> vm.deleteTask(task) }
            .setNegativeButton("Нет", null)
            .show()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == RESULT_OK && data != null) {
            val title = data.getStringExtra("title") ?: ""
            val desc = data.getStringExtra("desc") ?: ""
            val diff = data.getStringExtra("diff") ?: "Средняя"
            vm.addTask(title, desc, diff)
        }
    }
}