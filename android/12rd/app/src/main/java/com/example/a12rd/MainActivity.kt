package com.example.a12rd

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var isOn = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val ivBg = findViewById<ImageView>(R.id.ivBg)
        val lights = listOf(
            findViewById<ImageView>(R.id.ivLight1),
            findViewById<ImageView>(R.id.ivLight2),
            findViewById<ImageView>(R.id.ivLight3)
        )
        val btn = findViewById<ImageButton>(R.id.btnToggle)

        val lightOff = listOf(R.drawable.light11, R.drawable.light12, R.drawable.light13)
        val lightOn = listOf(R.drawable.light21, R.drawable.light22, R.drawable.light23)

        fun render() {
            ivBg.setImageResource(if (isOn) R.drawable.bg2 else R.drawable.bg1)
            lights.forEachIndexed { i, v ->
                v.setImageResource(if (isOn) lightOn[i] else lightOff[i])
            }
            btn.setImageResource(if (isOn) R.drawable.on else R.drawable.off)
        }

        savedInstanceState?.let { isOn = it.getBoolean("isOn") }
        render()

        btn.setOnClickListener {
            isOn = !isOn
            render()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean("isOn", isOn)
    }
}