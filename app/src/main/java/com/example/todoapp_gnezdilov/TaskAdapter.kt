package com.example.todoapp_gnezdilov

import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import android.graphics.Color

class TaskAdapter(
    private var tasks: List<Task>,
    private val onChecked: (Task, Boolean) -> Unit,
    private val onDelete: (Task) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvTaskTitle)
        val desc: TextView = view.findViewById(R.id.tvTaskDesc)
        val diff: TextView = view.findViewById(R.id.tvDifficulty)
        val cb: CheckBox = view.findViewById(R.id.cbCompleted)
        val del: ImageView = view.findViewById(R.id.ivDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.task_item, parent, false)
        return TaskViewHolder(v)
    }

    override fun onBindViewHolder(h: TaskViewHolder, pos: Int) {
        val t = tasks[pos]
        h.title.text = t.title
        h.desc.text = t.description
        h.diff.text = t.difficulty
        val diffColor = when (t.difficulty) {
            "Легкая" -> "#C8E6C9" // Светло-зеленый
            "Средняя" -> "#FFF59D" // Желтый
            "Сложная" -> "#FFCDD2" // Красный
            else -> "#E0E0E0"
        }
        h.diff.setBackgroundColor(Color.parseColor(diffColor))
        h.cb.setOnCheckedChangeListener(null)
        h.cb.isChecked = t.isCompleted
        h.cb.setOnCheckedChangeListener { _, isChecked -> onChecked(t, isChecked) }
        h.del.setOnClickListener { onDelete(t) }
        h.itemView.alpha = if (t.isCompleted) 0.5f else 1.0f
    }

    override fun getItemCount() = tasks.size

    fun update(newTasks: List<Task>) {
        tasks = newTasks
        notifyDataSetChanged()
    }
}