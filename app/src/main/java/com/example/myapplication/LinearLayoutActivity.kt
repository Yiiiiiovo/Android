package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity

/** 线性布局实验：用嵌套 LinearLayout + layout_weight 实现 4x4 网格。 */
class LinearLayoutActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_linear)
    }
}
