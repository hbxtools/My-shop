package com.example

import android.annotation.SuppressLint
import android.graphics.Color as AndroidColor
import android.os.Build
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.JsResult
import android.webkit.RenderProcessGoneDetail
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.data.WebAppBridge
import com.example.ui.theme.FastMailShopTheme

private val AdminSurfaceColor = Color(0xFF0F172A)
private val AdminAccentColor = Color(0xFFEA580C)

class AdminActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
        )
        setContent {
            FastMailShopTheme {
                FastMailAdminScreen()
            }
        }
    }
}

private data class AdminJsAlertState(
    val message: String,
    val result: JsResult,
)

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun FastMailAdminScreen() {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var webViewRef by remember { mutableStateOf<WebView?>(null) }
    var webViewGeneration by remember { mutableIntStateOf(0) }
    var canGoBackInApp by remember { mutableStateOf(false) }
    var isPageLoading by remember { mutableStateOf(true) }
    var activeJsAlert by remember { mutableStateOf<AdminJsAlertState?>(null) }

    DisposableEffect(lifecycleOwner, webViewRef) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                webViewRef?.evaluateJavascript(
                    "window.reloadFromStore && window.reloadFromStore();",
                    null,
                )
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    BackHandler(enabled = canGoBackInApp) {
        val webView = webViewRef ?: return@BackHandler
        webView.evaluateJavascript("window.handleAndroidBack && window.handleAndroidBack();") { raw ->
            if (raw != "true" && webView.canGoBack()) {
                webView.goBack()
            }
        }
    }

    DisposableEffect(webViewGeneration) {
        onDispose {
            activeJsAlert?.result?.cancel()
            webViewRef?.let { wv ->
                (wv.parent as? ViewGroup)?.removeView(wv)
                wv.destroy()
            }
            webViewRef = null
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AdminSurfaceColor)
            .windowInsetsPadding(WindowInsets.safeDrawing),
    ) {
        key(webViewGeneration) {
            AndroidView(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("admin_panel_webview"),
                factory = { ctx ->
                    WebView(ctx).apply {
                        layoutParams = ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT,
                        )
                        setBackgroundColor(AndroidColor.parseColor("#0F172A"))
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            setRendererPriorityPolicy(WebView.RENDERER_PRIORITY_IMPORTANT, false)
                        }

                    settings.apply {
                        javaScriptEnabled = true
                        domStorageEnabled = true
                        allowFileAccess = true
                        loadsImagesAutomatically = true
                        useWideViewPort = true
                        loadWithOverviewMode = true
                        mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
                    }

                    addJavascriptInterface(
                        WebAppBridge(
                            context = context.applicationContext,
                            onCanGoBackChanged = { canBack ->
                                post { canGoBackInApp = canBack }
                            },
                            onTelegramDeliveryResult = { refId, ok, detail ->
                                val quotedId = org.json.JSONObject.quote(refId)
                                val quotedDetail = org.json.JSONObject.quote(detail)
                                post {
                                    evaluateJavascript(
                                        "window.onTelegramDeliveryStatus && window.onTelegramDeliveryStatus($quotedId, $ok, $quotedDetail);",
                                        null,
                                    )
                                }
                            },
                        ),
                        "AndroidBridge",
                    )

                        webViewClient = object : WebViewClient() {
                            override fun onPageFinished(view: WebView?, url: String?) {
                                super.onPageFinished(view, url)
                                isPageLoading = false
                                view?.evaluateJavascript(
                                    "window.reloadFromStore && window.reloadFromStore();",
                                    null,
                                )
                            }

                            override fun onRenderProcessGone(
                                view: WebView?,
                                detail: RenderProcessGoneDetail?,
                            ): Boolean {
                                (view?.parent as? ViewGroup)?.removeView(view)
                                view?.destroy()
                                webViewRef = null
                                isPageLoading = true
                                webViewGeneration += 1
                                return true
                            }
                        }

                        webChromeClient = object : WebChromeClient() {
                            override fun onJsAlert(
                                view: WebView?,
                                url: String?,
                                message: String?,
                                result: JsResult?,
                            ): Boolean {
                                if (result != null) {
                                    activeJsAlert = AdminJsAlertState(
                                        message = message.orEmpty(),
                                        result = result,
                                    )
                                    return true
                                }
                                return super.onJsAlert(view, url, message, result)
                            }
                        }

                        loadUrl("file:///android_asset/fast_mail_admin.html")
                        webViewRef = this
                    }
                },
            )
        }

        if (isPageLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = AdminAccentColor,
            )
        }

        val currentAlert = activeJsAlert
        if (currentAlert != null) {
            AlertDialog(
                onDismissRequest = {
                    currentAlert.result.confirm()
                    activeJsAlert = null
                },
                title = {
                    Text(
                        text = "Elite Admin",
                        style = MaterialTheme.typography.titleMedium,
                    )
                },
                text = {
                    Text(
                        text = currentAlert.message,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            currentAlert.result.confirm()
                            activeJsAlert = null
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = AdminAccentColor),
                        modifier = Modifier.testTag("admin_alert_ok_button"),
                    ) {
                        Text("OK")
                    }
                },
            )
        }
    }
}
