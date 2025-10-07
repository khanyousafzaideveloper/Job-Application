package com.softech.imei_27jan25

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.net.toUri
import com.imeiapps.imei_grid_2jan25.BallClipRotateMultipleIndicator
import java.net.URLDecoder

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebPage_Icloud(url:String) {
    val isLoading = remember { mutableStateOf(true) } // Track the loading state


    Column {
        Box(modifier = Modifier.fillMaxSize()) {
            // WebView
            AndroidView(
                factory = { context ->
                    WebView(context).apply {
                        settings.javaScriptEnabled = true
                        settings.loadWithOverviewMode = true
                        settings.useWideViewPort = true
                        webViewClient = object : WebViewClient() {
                            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                                super.onPageStarted(view, url, favicon)
                                isLoading.value = true // Show loading indicator
                            }

                            override fun onPageFinished(view: WebView?, url: String?) {
                                super.onPageFinished(view, url)
                                isLoading.value = false // Hide loading indicator
                            }
                        }
                    }
                },
                modifier = Modifier.fillMaxSize(),
                update = { webView ->
                    webView.loadUrl(url)
                }
            )

            // Loading Indicator
            if (isLoading.value) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)), // Optional dim background
                    contentAlignment = Alignment.Center
                ) {
                    BallClipRotateMultipleIndicator()
                }
            }
        }
    }
}
