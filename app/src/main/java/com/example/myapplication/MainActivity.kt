package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var minEditText: TextInputEditText
    private lateinit var maxEditText: TextInputEditText
    private lateinit var generateButton: Button
    private lateinit var clearHistoryButton: Button
    private lateinit var resultText: TextView
    private lateinit var historyRecyclerView: RecyclerView
    private lateinit var historyAdapter: HistoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupRecyclerView()
        setupClickListeners()
    }

    private fun initViews() {
        minEditText = findViewById(R.id.minEditText)
        maxEditText = findViewById(R.id.maxEditText)
        generateButton = findViewById(R.id.generateButton)
        clearHistoryButton = findViewById(R.id.clearHistoryButton)
        resultText = findViewById(R.id.resultText)
        historyRecyclerView = findViewById(R.id.historyRecyclerView)
    }

    private fun setupRecyclerView() {
        historyAdapter = HistoryAdapter()
        historyRecyclerView.layoutManager = LinearLayoutManager(this)
        historyRecyclerView.adapter = historyAdapter
    }

    private fun setupClickListeners() {
        generateButton.setOnClickListener {
            generateRandomNumber()
        }

        clearHistoryButton.setOnClickListener {
            clearHistory()
        }
    }

    private fun generateRandomNumber() {
        // Получаем значения из полей ввода
        val minText = minEditText.text.toString()
        val maxText = maxEditText.text.toString()

        // Проверяем заполненность полей
        if (minText.isEmpty() || maxText.isEmpty()) {
            Toast.makeText(this, "Пожалуйста, заполните оба поля", Toast.LENGTH_SHORT).show()
            return
        }

        val min = minText.toInt()
        val max = maxText.toInt()

        // Проверяем корректность диапазона
        if (min >= max) {
            Toast.makeText(this, "Минимум должен быть меньше максимума!", Toast.LENGTH_SHORT).show()
            return
        }

        // Генерируем случайное число
        val randomNumber = (min..max).random()

        // Отображаем результат
        resultText.text = "Результат: $randomNumber"

        // Добавляем в историю
        historyAdapter.addItem(randomNumber, min, max)

        // Анимация или подсветка результата
        resultText.alpha = 0f
        resultText.animate()
            .alpha(1f)
            .setDuration(300)
            .start()

        // Показываем уведомление
        Toast.makeText(this, "Сгенерировано: $randomNumber", Toast.LENGTH_SHORT).show()
    }

    private fun clearHistory() {
        if (historyAdapter.itemCount > 0) {
            historyAdapter.clear()
            Toast.makeText(this, "История очищена", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "История уже пуста", Toast.LENGTH_SHORT).show()
        }
    }
}