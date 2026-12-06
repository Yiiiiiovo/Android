package com.example.myapplication

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.core.app.NotificationCompat

/** ListView 实验：SimpleAdapter 展示动物列表，点击弹出 Toast 并发送通知。 */
class ListViewActivity : ComponentActivity() {

    private val animals = listOf(
        "Lion" to R.drawable.lion,
        "Tiger" to R.drawable.tiger,
        "Monkey" to R.drawable.monkey,
        "Dog" to R.drawable.dog,
        "Cat" to R.drawable.cat,
        "Elephant" to R.drawable.elephant
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listview)

        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)
        }

        val data = animals.map { mapOf("name" to it.first, "image" to it.second) }
        val adapter = SimpleAdapter(
            this,
            data,
            R.layout.item_animal,
            arrayOf("name", "image"),
            intArrayOf(R.id.tvName, R.id.ivAnimal)
        )

        val listView = findViewById<ListView>(R.id.listView)
        listView.adapter = adapter
        listView.setOnItemClickListener { _, _, position, _ ->
            val name = animals[position].first
            Toast.makeText(this, name, Toast.LENGTH_SHORT).show()
            sendNotification(name)
        }
    }

    private fun sendNotification(title: String) {
        val manager = getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            manager.createNotificationChannel(
                NotificationChannel("animal", "Animal", NotificationManager.IMPORTANCE_DEFAULT)
            )
        }
        val notification = NotificationCompat.Builder(this, "animal")
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(title)
            .setContentText("你选中了 $title")
            .build()
        if (Build.VERSION.SDK_INT < 33 ||
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
        ) {
            manager.notify(1, notification)
        }
    }
}
