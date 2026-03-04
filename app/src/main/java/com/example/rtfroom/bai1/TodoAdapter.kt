package com.example.rtfroom.bai1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.rtfroom.R

class TodoAdapter(private val list: List<TodoItem>) :
    RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    class TodoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvId: TextView = view.findViewById(R.id.tvId)
        val tvUserId: TextView = view.findViewById(R.id.tvUserId)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvCompleted: TextView = view.findViewById(R.id.tvCompleted)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_todo, parent, false)
        return TodoViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val item = list[position]

        holder.tvId.text = "ID: ${item.id}"
        holder.tvUserId.text = "User ID: ${item.userId}"
        holder.tvTitle.text = item.title
        holder.tvCompleted.text = if (item.completed) "Completed: ✔" else "Completed: ✘"
    }
}