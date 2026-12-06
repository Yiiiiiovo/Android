package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

/** XML 菜单实验：字体大小、普通菜单项、字体颜色。 */
class MenuActivity : ComponentActivity() {

    private lateinit var tvTest: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)
        tvTest = findViewById(R.id.tvTest)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_test, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.fontSmall -> tvTest.textSize = 10f
            R.id.fontMedium -> tvTest.textSize = 16f
            R.id.fontLarge -> tvTest.textSize = 20f
            R.id.colorRed -> tvTest.setTextColor(Color.RED)
            R.id.colorBlack -> tvTest.setTextColor(Color.BLACK)
            R.id.menuToast -> Toast.makeText(this, "点击了普通菜单项", Toast.LENGTH_SHORT).show()
        }
        return true
    }
}
