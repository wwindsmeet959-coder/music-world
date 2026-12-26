package com.ar.music.app.ui.account

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.webkit.CookieManager
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.ar.music.app.data.remote.YtMusicClient
import kotlinx.coroutines.delay

/**
 * YouTube Music sign-in, the way the web page does it: Google's own sign-in page in a WebView.
 * When the page lands on music.youtube.com carrying the session cookies, they are kept (in the
 * app's private preferences) for signed-in requests — liked songs and playlists. The password
 * is only ever typed into Google's page, never seen by this app.
 */
class SignInActivity : ComponentActivity() {

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val webView = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            webViewClient = object : WebViewClient() {
                override fun onPageFinished(view: WebView?, url: String?) {
                    CookieManager.getInstance().flush()
                    maybeFinish(url)
                }
            }
            loadUrl(SIGN_IN_URL)
        }
        setContent {
            Column(modifier = Modifier.fillMaxSize()) {
                Text(
                    text = "Sign in to YouTube Music",
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                )
                AndroidView(
                    factory = { webView },
                    modifier = Modifier.fillMaxSize(),
                )
            }
            LaunchedEffect(Unit) {
                while (true) {
                    delay(900)
                    maybeFinish(webView.url)
                }
            }
        }
    }

    private fun maybeFinish(url: String?) {
        if (url == null || !url.startsWith("https://music.youtube.com")) return
        val cookies = CookieManager.getInstance().getCookie("https://music.youtube.com")
            ?: CookieManager.getInstance().getCookie("https://www.youtube.com")
            ?: return
        if (!cookies.contains("SAPISID") && !cookies.contains("__Secure-3PAPISID")) return
        getSharedPreferences(YtMusicClient.PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(YtMusicClient.KEY_COOKIE, cookies)
            .apply()
        setResult(Activity.RESULT_OK)
        finish()
    }

    private companion object {
        const val SIGN_IN_URL =
            "https://accounts.google.com/ServiceLogin?service=youtube&continue=https://music.youtube.com/"
    }
}
