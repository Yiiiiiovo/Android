package com.example.myapplication

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts

/** 实验4-1：调用系统照片选择器选择并预览图片。 */
class PhotoPickerActivity : ComponentActivity() {

    private lateinit var ivPreview: ImageView
    private lateinit var tvEmpty: TextView
    private lateinit var btnPick: Button

    private val pickImage =
        registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri: Uri? ->
            if (uri != null) {
                ivPreview.setImageURI(uri)
                ivPreview.visibility = View.VISIBLE
                tvEmpty.visibility = View.GONE
                btnPick.text = "重新选择"
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_photo_picker)

        ivPreview = findViewById(R.id.ivPreview)
        tvEmpty = findViewById(R.id.tvEmpty)
        btnPick = findViewById(R.id.btnPick)

        btnPick.setOnClickListener {
            pickImage.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        }
    }
}
