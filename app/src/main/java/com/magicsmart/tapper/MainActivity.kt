
package com.magicsmart.tapper

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    private var running = false
    private lateinit var status: TextView
    private lateinit var startButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 40, 32, 40)
            setBackgroundColor(Color.rgb(15, 18, 35))
        }

        val title = TextView(this).apply {
            text = "MAGIC SMART TAPPER"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val version = TextView(this).apply {
            text = "VERSION 2.0"
            textSize = 14f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "\nSTATUS: READY\n\nTile recognition: Not enabled"
            textSize = 17f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        startButton = Button(this).apply {
            text = "START"
            setOnClickListener {
                running = !running
                updateStatus()
            }
        }

        val stopButton = Button(this).apply {
            text = "STOP"
            setOnClickListener {
                running = false
                updateStatus()
            }
        }

        val footer = TextView(this).apply {
            text = "\nSmart Tapper 2.0\nScreen analysis is not connected yet."
            textSize = 13f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(version)
        layout.addView(status)
        layout.addView(startButton)
        layout.addView(stopButton)
        layout.addView(footer)

        setContentView(layout)
    }

    private fun updateStatus() {
        if (running) {
            status.text = "\nSTATUS: START REQUESTED\n\nRecognition is not connected yet."
            startButton.text = "PAUSE"
        } else {
            status.text = "\nSTATUS: STOPPED\n\nRecognition is not enabled."
            startButton.text = "START"
        }
    }
}
