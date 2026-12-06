package org.plentysoftware.mail

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import app.k9mail.feature.launcher.FeatureLauncherActivity
import app.k9mail.feature.launcher.FeatureLauncherTarget
import net.thunderbird.app.common.R
import org.fossify.commons.activities.BaseSimpleActivity
import org.fossify.commons.extensions.getProperBackgroundColor
import org.fossify.commons.extensions.getProperTextColor
import org.plentysoftware.connect.Connect
import org.plentysoftware.mail.ui.PlentyHostActivity
import org.plentysoftware.share.PlentyScanActivity
import org.plentysoftware.theme.PlentyTheme
import org.plentysoftware.ui.PlentyUi
import com.fsck.k9.ui.R as UiR

/**
 * "Set up your first account": shown after the welcome until Mail has an account. The big button opens the usual
 * add-your-email screen; the other ways bring accounts back from Plenty Connect, a settings file or Thunderbird on a
 * computer.
 */
class FirstAccountActivity : BaseSimpleActivity() {
    override fun getAppIconIDs() = arrayListOf<Int>()
    override fun getAppLauncherName() = ""
    override fun getRepositoryName() = null

    private lateinit var root: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        open.add(java.lang.ref.WeakReference(this))
        root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        setContentView(root)
    }

    override fun onResume() {
        super.onResume()
        // An account came in some other way (an import, a restore): on to the mail
        if (PlentyMail.hasAccount()) {
            PlentyMail.next(this)
            finish()
            return
        }
        draw()
    }

    private fun dp(v: Int) = PlentyUi.dp(this, v)

    private fun draw() {
        root.removeAllViews()
        val bg = getProperBackgroundColor()
        root.setBackgroundColor(bg)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        WindowCompat.getInsetsController(window, window.decorView).apply {
            val light = PlentyTheme.luminance(bg) > LIGHT_PAGE
            isAppearanceLightStatusBars = light
            isAppearanceLightNavigationBars = light
        }

        val scroll = ScrollView(this).apply { isFillViewport = true }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(24), dp(40), dp(24), dp(16))
        }
        scroll.addView(page)
        root.addView(scroll, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))

        page.addView(
            ImageView(this).apply {
                setImageResource(applicationInfo.icon)
                importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
            },
            LinearLayout.LayoutParams(dp(104), dp(104)).apply { bottomMargin = dp(20) },
        )
        page.addView(
            PlentyUi.text(this, getString(R.string.pm_first_title), 1.7f, bold = true).apply {
                gravity = Gravity.CENTER
                ViewCompat.setAccessibilityHeading(this, true)
            },
        )
        page.addView(
            PlentyUi.text(this, getString(R.string.pm_first_body), 1.02f).apply {
                gravity = Gravity.CENTER
                alpha = 0.85f
                setPadding(0, dp(12), 0, dp(20))
            },
        )

        // The other ways, as a card of rows like a Plenty settings page
        page.addView(
            PlentyUi.text(this, getString(R.string.pm_first_other_ways), 0.9f, PlentyTheme.textAccent(this), bold = true).apply {
                setPadding(dp(8), dp(8), 0, dp(8))
                ViewCompat.setAccessibilityHeading(this, true)
            },
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT),
        )
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            PlentyUi.card(this, 20)
            clipToOutline = true
        }
        val joined = Connect.client(this).isJoined
        // a backup on Plenty Connect, or one your other phone sent (Other ways to sync)
        if (joined || MailSync.received(this).isNotEmpty()) {
            row(card, UiR.drawable.pm_ic_restore, getString(R.string.pm_first_restore)) {
                startActivity(Intent(this, MailRestoreActivity::class.java))
            }
        }
        row(card, UiR.drawable.pm_ic_outbox, getString(R.string.pm_first_import)) {
            PlentyHostActivity.start(this, PlentyHostActivity.IMPORT)
        }
        row(card, UiR.drawable.pm_ic_qr, getString(R.string.pm_first_scan)) {
            PlentyHostActivity.start(this, PlentyHostActivity.SCAN)
        }
        if (!joined) {
            row(card, UiR.drawable.pm_ic_refresh, getString(R.string.pm_first_join)) {
                PlentyScanActivity.start(this, PlentyScanActivity.JOIN)
            }
        }
        page.addView(card, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))

        val buttons = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(24), dp(8), dp(24), dp(20))
        }
        buttons.addView(mainButton(getString(R.string.pm_first_button)) { setUpAccount(this) })
        root.addView(buttons)
    }

    private fun row(card: LinearLayout, icon: Int, label: String, onClick: () -> Unit) {
        val accent = PlentyTheme.buttonColor(this)
        val line = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            minimumHeight = dp(if (PlentyTheme.bigTouch(this@FirstAccountActivity)) 64 else 56)
            setPadding(dp(16), dp(6), dp(12), dp(6))
            isClickable = true
            isFocusable = true
            contentDescription = label
            background = android.util.TypedValue().let { tv ->
                theme.resolveAttribute(android.R.attr.selectableItemBackground, tv, true)
                androidx.core.content.ContextCompat.getDrawable(this@FirstAccountActivity, tv.resourceId)
            }
            setOnClickListener { onClick() }
        }
        val tile = android.widget.FrameLayout(this).apply {
            background = PlentyUi.rounded(this@FirstAccountActivity, accent, 10)
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
        }
        tile.addView(
            ImageView(this).apply {
                setImageResource(icon)
                imageTintList = android.content.res.ColorStateList.valueOf(PlentyTheme.onColor(accent))
            },
            android.widget.FrameLayout.LayoutParams(dp(20), dp(20), Gravity.CENTER),
        )
        line.addView(tile, LinearLayout.LayoutParams(dp(36), dp(36)))
        line.addView(
            PlentyUi.text(this, label, 1f).apply {
                setPadding(dp(14), 0, dp(8), 0)
                importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
            },
            LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f),
        )
        line.addView(
            ImageView(this).apply {
                setImageResource(UiR.drawable.pm_ic_chevron)
                imageTintList = android.content.res.ColorStateList.valueOf(getProperTextColor())
                alpha = 0.5f
                importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
            },
            LinearLayout.LayoutParams(dp(18), dp(18)),
        )
        if (card.childCount > 0) {
            card.addView(
                View(this).apply {
                    setBackgroundColor(PlentyTheme.mix(getProperTextColor(), getProperBackgroundColor(), DIVIDER))
                },
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 1).apply { leftMargin = dp(66) },
            )
        }
        card.addView(line, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
    }

    private fun mainButton(label: String, onClick: () -> Unit) = TextView(this).apply {
        val accent = PlentyTheme.buttonColor(this@FirstAccountActivity)
        text = label
        gravity = Gravity.CENTER
        setTypeface(typeface, Typeface.BOLD)
        textSize = BUTTON_TEXT
        minHeight = dp(if (PlentyTheme.bigTouch(this@FirstAccountActivity)) 60 else 54)
        setTextColor(PlentyTheme.onColor(accent))
        background = PlentyUi.rounded(this@FirstAccountActivity, accent, 27)
        isClickable = true
        isFocusable = true
        contentDescription = label
        setOnClickListener { onClick() }
    }

    override fun onDestroy() {
        open.removeAll { it.get() == null || it.get() === this }
        super.onDestroy()
    }

    companion object {
        private val open = java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<FirstAccountActivity>>()

        /** The mail is showing: this screen's job is done. */
        fun finishAll() {
            open.forEach { it.get()?.finish() }
            open.clear()
        }

        private const val LIGHT_PAGE = 0.5
        private const val DIVIDER = 0.88f
        private const val BUTTON_TEXT = 17f

        fun start(activity: Activity) {
            activity.startActivity(Intent(activity, FirstAccountActivity::class.java))
        }

        /** The add-your-email screens (the provider guides, then notifications), then the mail. */
        fun setUpAccount(activity: Activity) {
            FeatureLauncherActivity.launch(activity, FeatureLauncherTarget.Onboarding)
        }
    }
}
