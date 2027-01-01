package com.pos.app

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import org.json.JSONObject
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {
    private lateinit var webView: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        webView = WebView(this)
        setContentView(webView)
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.allowFileAccess = true
        webView.settings.allowContentAccess = true
        webView.webChromeClient = WebChromeClient()
        webView.webViewClient = WebViewClient()
        webView.addJavascriptInterface(PosBridge(), "POSNative")
        webView.loadUrl("file:///android_asset/index.html")
    }

    inner class PosBridge {
        @JavascriptInterface
        fun saveBackup(json: String) {
            try {
                val dir = File(filesDir, "backups")
                if (!dir.exists()) dir.mkdirs()
                val stamp = SimpleDateFormat("yyyy-MM-dd_HH-mm", Locale.US).format(Date())
                File(dir, "POS-backup-$stamp.json").writeText(json)
                File(dir, "latest-backup.json").writeText(json)
                runOnUiThread { Toast.makeText(this@MainActivity, "Automatic backup saved", Toast.LENGTH_SHORT).show() }
            } catch (_: Exception) {
                runOnUiThread { Toast.makeText(this@MainActivity, "Backup could not be saved", Toast.LENGTH_LONG).show() }
            }
        }

        @JavascriptInterface
        fun backupInfo(): String {
            val file = File(filesDir, "backups/latest-backup.json")
            return if (file.exists()) file.lastModified().toString() else ""
        }

        @JavascriptInterface
        fun restoreLatest(): String {
            return try {
                val file = File(filesDir, "backups/latest-backup.json")
                if (file.exists()) file.readText() else ""
            } catch (_: Exception) { "" }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        webView.evaluateJavascript("if(window.closeDrawer){closeDrawer()}else{showPage('home')}", null)
    }
}
