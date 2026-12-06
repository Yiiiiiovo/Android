package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/** RecyclerView 实验：点击显示名称，添加记录后列表立即更新。 */
class RecyclerViewActivity : ComponentActivity() {

    private val allAnimals = listOf(
        "Lion" to R.drawable.lion,
        "Tiger" to R.drawable.tiger,
        "Monkey" to R.drawable.monkey,
        "Dog" to R.drawable.dog,
        "Cat" to R.drawable.cat,
        "Elephant" to R.drawable.elephant
    )

    private val items = allAnimals.toMutableList()
    private var addIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recyclerview)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        val adapter = AnimalAdapter(items) { name ->
            Toast.makeText(this, name, Toast.LENGTH_SHORT).show()
        }
        recyclerView.adapter = adapter

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            items.add(allAnimals[addIndex % allAnimals.size])
            addIndex++
            adapter.notifyItemInserted(items.size - 1)
            recyclerView.scrollToPosition(items.size - 1)
        }
    }
}
