package com.liuyuanhai.constraintlayout

import android.os.Bundle
import androidx.activity.ComponentActivity

/**
 * Flow（流式布局）演示：
 * 布局使用 activity_flow.xml。
 *
 * 启动方式（adb）：
 *   adb shell am start -n com.liuyuanhai.constraintlayout/.FlowActivity
 */
class FlowActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_flow)
    }
}
