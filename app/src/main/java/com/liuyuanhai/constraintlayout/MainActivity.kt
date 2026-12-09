package com.liuyuanhai.constraintlayout

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btn_go_placeholder).setOnClickListener {
            startActivity(Intent(this, PlaceholderActivity::class.java))
        }

        findViewById<Button>(R.id.btn_go_flow).setOnClickListener {
            startActivity(Intent(this, FlowActivity::class.java))
        }
    }
}