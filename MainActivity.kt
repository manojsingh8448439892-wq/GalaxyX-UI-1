package com.galaxyx.launcher

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val ink = Color.rgb(27, 30, 39)
    private val muted = Color.rgb(112, 116, 130)
    private val accent = Color.rgb(74, 91, 190)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(238, 241, 250)
        window.navigationBarColor = Color.rgb(238, 241, 250)
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or
                View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        showHome()
    }

    private fun showHome() {
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(28), dp(22), dp(18))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(238, 241, 250), Color.rgb(250, 247, 244))
            )
        }

        val date = TextView(this).apply {
            text = "GALAXYX  •  YOUR SPACE"
            textSize = 11f
            setTextColor(muted)
            letterSpacing = 0.12f
        }
        page.addView(date)

        val clock = TextView(this).apply {
            text = java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(java.util.Date())
            textSize = 52f
            typeface = Typeface.create("sans-serif", Typeface.NORMAL)
            setTextColor(ink)
            setPadding(0, dp(22), 0, 0)
        }
        page.addView(clock)

        val subtitle = TextView(this).apply {
            text = java.text.SimpleDateFormat("EEEE, d MMMM", java.util.Locale.getDefault()).format(java.util.Date())
            textSize = 14f
            setTextColor(muted)
        }
        page.addView(subtitle)

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(16), dp(18), dp(16))
            background = rounded(Color.rgb(255, 255, 255), 24)
        }
        val cardTitle = TextView(this).apply {
            text = "A calmer, smoother home"
            textSize = 17f
            setTextColor(ink)
            setTypeface(null, Typeface.BOLD)
        }
        val cardBody = TextView(this).apply {
            text = "ColorOS-inspired design • lightweight launcher"
            textSize = 12f
            setTextColor(muted)
            setPadding(0, dp(6), 0, 0)
        }
        card.addView(cardTitle)
        card.addView(cardBody)
        val cardParams = LinearLayout.LayoutParams(-1, -2).apply {
            topMargin = dp(26)
            bottomMargin = dp(24)
        }
        page.addView(card, cardParams)

        val section = TextView(this).apply {
            text = "YOUR APPS"
            textSize = 11f
            setTextColor(muted)
            letterSpacing = 0.12f
            setPadding(0, 0, 0, dp(12))
        }
        page.addView(section)

        val scroll = ScrollView(this)
        val grid = GridLayout(this).apply {
            columnCount = 4
            useDefaultMargins = false
        }
        val apps = getLauncherApps()
        for (app in apps) {
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(dp(4), dp(10), dp(4), dp(10))
                isClickable = true
                isFocusable = true
                setOnClickListener {
                    try {
                        startActivity(packageManager.getLaunchIntentForPackage(app.activityInfo.packageName))
                    } catch (_: Exception) { }
            }
            }
            val icon = TextView(this).apply {
                text = app.loadLabel(packageManager).toString().take(1).uppercase()
                textSize = 19f
                gravity = Gravity.CENTER
                setTextColor(Color.WHITE)
                background = rounded(accent, 18)
                layoutParams = LinearLayout.LayoutParams(dp(48), dp(48))
            }
            val label = TextView(this).apply {
                text = app.loadLabel(packageManager).toString()
                textSize = 10f
                setTextColor(ink)
                gravity = Gravity.CENTER
                maxLines = 1
                ellipsize = android.text.TextUtils.TruncateAt.END
                setPadding(0, dp(6), 0, 0)
            }
            item.addView(icon)
            item.addView(label)
            grid.addView(item, GridLayout.LayoutParams().apply {
                width = 0
                height = -2
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
            })
        }
        scroll.addView(grid)
        page.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        val hint = TextView(this).apply {
            text = "Tip: Set GalaxyX UI as your default Home app in Settings."
            textSize = 11f
            setTextColor(muted)
            gravity = Gravity.CENTER
            setPadding(0, dp(12), 0, 0)
        }
        page.addView(hint)
        setContentView(page)
    }

    private fun getLauncherApps() = packageManager.queryIntentActivities(
        Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER), 0
    ).sortedBy { it.loadLabel(packageManager).toString().lowercase() }

    private fun rounded(color: Int, radius: Int) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(radius).toFloat()
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
