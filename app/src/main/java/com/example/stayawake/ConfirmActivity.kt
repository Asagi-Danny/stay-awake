package com.example.stayawake

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.Gravity
import android.view.WindowManager
import android.widget.*

class ConfirmActivity : Activity() {
    private val prefs by lazy { getSharedPreferences("stayawake", MODE_PRIVATE) }
    private var timer: CountDownTimer? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
        }
        box.addView(TextView(this).apply {
            text = "KAMU MASIH TERJAGA?"
            textSize = 25f
            gravity = Gravity.CENTER
        })
        val countdown = TextView(this).apply { textSize = 34f; gravity = Gravity.CENTER }
        box.addView(countdown)
        val code = EditText(this).apply {
            hint = "Masukkan kode"
            inputType = 2 or 16
            gravity = Gravity.CENTER
        }
        box.addView(code)
        box.addView(Button(this).apply {
            text = "Konfirmasi"
            setOnClickListener {
                if (code.text.toString() == (prefs.getString("pin", "2468") ?: "2468")) {
                    prefs.edit().putLong("last_interaction", System.currentTimeMillis()).apply()
                    timer?.cancel()
                    finish()
                } else {
                    Toast.makeText(this@ConfirmActivity, "Kode salah", Toast.LENGTH_SHORT).show()
                    code.setText("")
                }
            }
        })
        setContentView(box)
        val graceMs = prefs.getInt("grace", 2) * 60_000L
        timer = object : CountDownTimer(graceMs, 1000) {
            override fun onTick(ms: Long) { countdown.text = "Waktu: ${ms / 1000}s" }
            override fun onFinish() {
                startService(Intent(this@ConfirmActivity, AlarmService::class.java))
                finish()
            }
        }.start()
    }
    override fun onDestroy() { timer?.cancel(); super.onDestroy() }
}
