package com.maya.ai

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val screen = TextView(this)
        screen.text = "MAYA AI\nYour AI Assistant"
        screen.textSize = 28f
        screen.setPadding(32, 100, 32, 32)

        setContentView(screen)
    }
}
