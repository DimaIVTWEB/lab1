package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class HistoryItem(
    val number: Int,
    val min: Int,
    val max: Int,
    val timestamp: Long
)

class HistoryAdapter : RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    private val items = mutableListOf<HistoryItem>()

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val numberIndex: TextView = itemView.findViewById(R.id.numberIndex)
        val generatedNumber: TextView = itemView.findViewById(R.id.generatedNumber)
        val rangeText: TextView = itemView.findViewById(R.id.rangeText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_history, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        // Нумерация с конца списка (последний добавленный = 1)
        holder.numberIndex.text = "${items.size - position}"
        holder.generatedNumber.text = item.number.toString()
        holder.rangeText.text = "[${item.min}-${item.max}]"
    }

    override fun getItemCount(): Int = items.size

    fun addItem(number: Int, min: Int, max: Int) {
        items.add(0, HistoryItem(number, min, max, System.currentTimeMillis()))
        notifyItemInserted(0)
        // Уведомляем об изменении всего диапазона для корректной перенумерации
        notifyItemRangeChanged(0, items.size)
    }

    fun clear() {
        val size = items.size
        items.clear()
        notifyItemRangeRemoved(0, size)
    }
}