package com.example.stayawake

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.*
import android.text.InputType

class MainActivity : Activity() {
    private val prefs by lazy { getSharedPreferences("stayawake", MODE_PRIVATE) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 24)
        }
        layout.addView(TextView(this).apply {
            text = "StayAwake"
            textSize = 28f
        })
        layout.addView(TextView(this).apply {
            text = "Pengingat jika tidak ada interaksi layar. Aktifkan layanan aksesibilitas agar aktivitas di aplikasi lain dapat dipantau."
            textSize = 15f
        })
        val idle = EditText(this).apply {
            hint = "Menit tanpa sentuhan (default 5)"
            inputType = InputType.TYPE_CLASS_NUMBER
            setText(prefs.getInt("idle", 5).toString())
        }
        val grace = EditText(this).apply {
            hint = "Menit untuk memasukkan kode (default 2)"
            inputType = InputType.TYPE_CLASS_NUMBER
            setText(prefs.getInt("grace", 2).toString())
        }
        val pin = EditText(this).apply {
            hint = "Kode konfirmasi (default 2468)"
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_VARIATION_PASSWORD
            setText(prefs.getString("pin", "2468"))
        }
        layout.addView(idle); layout.addView(grace); layout.addView(pin)
        layout.addView(Button(this).apply {
            text = "Simpan pengaturan"
            setOnClickListener {
                val i = idle.text.toString().toIntOrNull()?.coerceIn(1, 120) ?: 5
                val g = grace.text.toString().toIntOrNull()?.coerceIn(1, 30) ?: 2
                val p = pin.text.toString().takeIf { it.length in 4..8 } ?: "2468"
                prefs.edit().putInt("idle", i).putInt("grace", g).putString("pin", p).apply()
                Toast.makeText(this@MainActivity, "Pengaturan disimpan", Toast.LENGTH_SHORT).show()
            }
        })
        layout.addView(Button(this).apply {
            text = "Aktifkan pemantauan (Aksesibilitas)"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        })
        layout.addView(Button(this).apply {
            text = "Mulai alarm uji"
            setOnClickListener { startService(Intent(this@MainActivity, AlarmService::class.java)) }
        })
        layout.addView(TextView(this).apply {
            text = "Catatan: versi awal ini hanya dapat mendeteksi event interaksi yang dilaporkan Android (mis. klik, fokus, teks, scroll). Tidak semua sentuhan kosong/gestur pada semua aplikasi dilaporkan. Uji dulu pada perangkatmu."
            textSize = 13f
        })
        setContentView(ScrollView(this).apply { addView(layout) })
    }
}
