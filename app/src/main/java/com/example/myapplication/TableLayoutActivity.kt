package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity

/** 表格布局实验：用 TableLayout + TableRow 实现 Hello TableLayout 菜单。 */
class TableLayoutActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_table)
    }
}
