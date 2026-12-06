package com.example.myapplication

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity

/** 实验4-2：用隐式 Intent 调用系统应用。 */
class IntentToolboxActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_intent_toolbox)

        findViewById<Button>(R.id.btnWeb).setOnClickListener {
            start(Intent(Intent.ACTION_VIEW, Uri.parse("https://developer.android.com")))
        }
        findViewById<Button>(R.id.btnDial).setOnClickListener {
            start(Intent(Intent.ACTION_DIAL, Uri.parse("tel:10086")))
        }
        findViewById<Button>(R.id.btnSms).setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:10086"))
            intent.putExtra("sms_body", "你好，这是预填的短信内容")
            start(intent)
        }
        findViewById<Button>(R.id.btnMap).setOnClickListener {
            start(Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=福建师范大学")))
        }
        findViewById<Button>(R.id.btnMail).setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:someone@example.com"))
            intent.putExtra(Intent.EXTRA_SUBJECT, "实验四邮件主题")
            intent.putExtra(Intent.EXTRA_TEXT, "这是预填的邮件正文")
            start(intent)
        }
        findViewById<Button>(R.id.btnShare).setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, "这是要分享的文本内容")
            start(Intent.createChooser(intent, "分享文本"))
        }
        findViewById<Button>(R.id.btnSettings).setOnClickListener {
            start(Intent(Settings.ACTION_SETTINGS))
        }
    }

    private fun start(intent: Intent) {
        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, "没有可以处理该操作的应用", Toast.LENGTH_SHORT).show()
        }
    }
}
