package com.liuyuanhai.constraintlayout

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.constraintlayout.widget.Placeholder

/**
 * 占位符（Placeholder）演示：
 * 布局使用 activity_main_children_13.xml，点击任意卡片即可将其切换到占位区。
 *
 * 启动方式（adb）：
 *   adb shell am start -n com.liuyuanhai.constraintlayout/.PlaceholderActivity
 */
class PlaceholderActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_children_13)

        val placeholder = findViewById<Placeholder>(R.id.placeholder)
        val cardGreen = findViewById<TextView>(R.id.card_green)
        val cardBlue = findViewById<TextView>(R.id.card_blue)
        val cardRed = findViewById<TextView>(R.id.card_red)

        // 点击卡片，将其移动到占位区（其余卡片自动回到原位）
        listOf(cardGreen, cardBlue, cardRed).forEach { card ->
            card.isClickable = true
            card.setOnClickListener { placeholder.setContentId(card.id) }
        }
    }
}
