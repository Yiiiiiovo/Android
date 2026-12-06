package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity

/**
 * 实验入口：列出各实验界面，点击进入对应 Activity。
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnLinear).setOnClickListener {
            startActivity(Intent(this, LinearLayoutActivity::class.java))
        }
        findViewById<Button>(R.id.btnTable).setOnClickListener {
            startActivity(Intent(this, TableLayoutActivity::class.java))
        }
        findViewById<Button>(R.id.btnConstraint).setOnClickListener {
            startActivity(Intent(this, ConstraintLayoutActivity::class.java))
        }
        findViewById<Button>(R.id.btnConstraint2).setOnClickListener {
            startActivity(Intent(this, ConstraintLayout2Activity::class.java))
        }
        findViewById<Button>(R.id.btnCompose).setOnClickListener {
            startActivity(Intent(this, ComposeActivity::class.java))
        }
        findViewById<Button>(R.id.btnListView).setOnClickListener {
            startActivity(Intent(this, ListViewActivity::class.java))
        }
        findViewById<Button>(R.id.btnDialog).setOnClickListener {
            startActivity(Intent(this, DialogActivity::class.java))
        }
        findViewById<Button>(R.id.btnMenu).setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
        }
        findViewById<Button>(R.id.btnActionMode).setOnClickListener {
            startActivity(Intent(this, ActionModeActivity::class.java))
        }
        findViewById<Button>(R.id.btnRecycler).setOnClickListener {
            startActivity(Intent(this, RecyclerViewActivity::class.java))
        }
        findViewById<Button>(R.id.btnPhotoPicker).setOnClickListener {
            startActivity(Intent(this, PhotoPickerActivity::class.java))
        }
        findViewById<Button>(R.id.btnIntentToolbox).setOnClickListener {
            startActivity(Intent(this, IntentToolboxActivity::class.java))
        }
    }
}
