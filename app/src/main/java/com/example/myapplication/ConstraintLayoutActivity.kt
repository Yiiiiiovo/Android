package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity

/** 约束布局实验1：用 ConstraintLayout 链（chain）实现计算器键盘。 */
class ConstraintLayoutActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_constraint)
    }
}
