package com.kullanvibe.mobile

import android.app.Activity
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(24), dp(32), dp(24), dp(24))
        }

        val title = TextView(this).apply {
            text = "Kullan Vibe v2"
            textSize = 26f
            setTextColor(0xFF17202A.toInt())
            gravity = Gravity.CENTER
        }
        root.addView(title, matchWrap())

        val intro = TextView(this).apply {
            text = "Android tap recorder and looper\n\nEnable the accessibility service below. The floating controls include recording, playback, speed, cooldown, and minimize/restore."
            textSize = 16f
            setTextColor(0xFF34495E.toInt())
            gravity = Gravity.CENTER
            setPadding(0, dp(18), 0, dp(18))
        }
        root.addView(intro, matchWrap())

        val openSettings = Button(this).apply {
            text = "OPEN ACCESSIBILITY SETTINGS"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }
        root.addView(openSettings, matchWrap())

        status = TextView(this).apply {
            textSize = 14f
            setTextColor(0xFF566573.toInt())
            gravity = Gravity.CENTER
            setPadding(0, dp(20), 0, 0)
        }
        root.addView(status, matchWrap())

        val note = TextView(this).apply {
            text = "\nHow to use\n1. Enable ‘Kullan Vibe Macro’ in Accessibility settings.\n2. Return to your game. The floating panel will appear.\n3. Tap REC, perform one-finger taps, then tap DONE.\n4. Adjust cooldown and speed as needed. Use − in the panel header to minimize and + to restore.\n5. Tap PLAY to loop the sequence. Tap STOP to end it.\n\nRecording forwards one-finger touches to the app underneath. Very rapid near-identical repeated touches within 85ms may be treated as duplicate input. Two-finger gestures are not supported while recording. Use macros only where the app/game rules allow them."
            textSize = 14f
            setTextColor(0xFF34495E.toInt())
            setPadding(0, dp(18), 0, 0)
        }
        root.addView(note, matchWrap())

        setContentView(root)
    }

    override fun onResume() {
        super.onResume()
        status.text = if (isServiceEnabled()) {
            "Accessibility service: ENABLED\nThe floating panel should be available."
        } else {
            "Accessibility service: NOT ENABLED\nOpen settings and switch it on."
        }
    }

    private fun isServiceEnabled(): Boolean {
        val component = ComponentName(this, MacroAccessibilityService::class.java)
        val enabled = Settings.Secure.getString(
            contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        ) ?: return false
        return enabled.split(':').any { it.equals(component.flattenToString(), ignoreCase = true) }
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
