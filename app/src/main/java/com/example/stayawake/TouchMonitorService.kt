package com.example.stayawake

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.view.accessibility.AccessibilityEvent
import android.os.Handler
import android.os.Looper

class TouchMonitorService : AccessibilityService() {
    private val handler = Handler(Looper.getMainLooper())
    private val prefs by lazy { getSharedPreferences("stayawake", MODE_PRIVATE) }
    private var promptShown = false

    private val checker = object : Runnable {
        override fun run() {
            val idleMs = (prefs.getInt("idle", 5) * 60_000L)
            val last = prefs.getLong("last_interaction", System.currentTimeMillis())
            if (!promptShown && System.currentTimeMillis() - last >= idleMs) {
                promptShown = true
                startActivity(Intent(this@TouchMonitorService, ConfirmActivity::class.java)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP))
            }
            handler.postDelayed(this, 1000)
        }
    }

    override fun onServiceConnected() {
        prefs.edit().putLong("last_interaction", System.currentTimeMillis()).apply()
        handler.post(checker)
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return
        when (event.eventType) {
            AccessibilityEvent.TYPE_VIEW_CLICKED,
            AccessibilityEvent.TYPE_VIEW_FOCUSED,
            AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED,
            AccessibilityEvent.TYPE_VIEW_SCROLLED,
            AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED -> {
                prefs.edit().putLong("last_interaction", System.currentTimeMillis()).apply()
                promptShown = false
            }
        }
    }

    override fun onInterrupt() {}
    override fun onDestroy() {
        handler.removeCallbacks(checker)
        super.onDestroy()
    }
}
