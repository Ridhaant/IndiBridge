package com.example.indibridge

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.webkit.*

class MainActivity : Activity() {
    private lateinit var browser: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        browser = WebView(this)
        browser.fitsSystemWindows = false
        browser.settings.javaScriptEnabled = true
        browser.settings.domStorageEnabled = true
        browser.webChromeClient = WebChromeClient()
        browser.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val uri = request?.url ?: return false
                if (uri.scheme == "http" || uri.scheme == "https") {
                    startActivity(Intent(Intent.ACTION_VIEW, uri))
                    return true
                }
                return false
            }
        }
        val root = android.widget.FrameLayout(this); root.setBackgroundColor(
            android.graphics.Color.rgb(
                16,
                44,
                40
            )
        ); root.setOnApplyWindowInsetsListener { v, i ->
            if (android.os.Build.VERSION.SDK_INT >= 30) {
                val bars = i.getInsets(android.view.WindowInsets.Type.systemBars());
                val ime = i.getInsets(android.view.WindowInsets.Type.ime()); v.setPadding(
                    bars.left,
                    bars.top,
                    bars.right,
                    maxOf(bars.bottom, ime.bottom)
                )
            } else {
                v.setPadding(
                    i.systemWindowInsetLeft,
                    i.systemWindowInsetTop,
                    i.systemWindowInsetRight,
                    i.systemWindowInsetBottom
                )
            }; i
        }; root.addView(browser); window.statusBarColor =
            android.graphics.Color.rgb(16, 44, 40); window.navigationBarColor =
            android.graphics.Color.rgb(16, 44, 40); setContentView(root)
        browser.loadUrl("file:///android_asset/index.html")
    }

    override fun onBackPressed() {
        if (browser.canGoBack()) browser.goBack() else super.onBackPressed()
    }
}