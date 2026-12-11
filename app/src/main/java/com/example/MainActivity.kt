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
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.data.WebAppBridge
import com.example.ui.theme.FastMailShopTheme
import kotlinx.coroutines.delay

private val MintSurfaceColor = Color(0xFFFFF7ED)
private val AccentButtonColor = Color(0xFFFF7A00)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                AndroidColor.TRANSPARENT,
                AndroidColor.TRANSPARENT,
            ),
            navigationBarStyle = SystemBarStyle.light(
                AndroidColor.TRANSPARENT,
                AndroidColor.TRANSPARENT,
            ),
        )
        setContent {
            FastMailShopTheme {
                FastMailWebAppScreen()
            }
        }
    }
}

private data class JsAlertState(
    val message: String,
    val result: JsResult,
)

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun FastMailWebAppScreen() {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var webViewRef by remember { mutableStateOf<WebView?>(null) }
    var webViewGeneration by remember { mutableIntStateOf(0) }
    var canGoBackInApp by remember { mutableStateOf(false) }
    var isPageLoading by remember { mutableStateOf(true) }
    var minSplashElapsed by remember { mutableStateOf(false) }
    var activeJsAlert by remember { mutableStateOf<JsAlertState?>(null) }

    LaunchedEffect(Unit) {
        delay(1450L)
        minSplashElapsed = true
    }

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
            .background(MintSurfaceColor)
            .windowInsetsPadding(WindowInsets.safeDrawing),
    ) {
        key(webViewGeneration) {
            AndroidView(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("fast_mail_webview"),
                factory = { ctx ->
                    WebView(ctx).apply {
                        layoutParams = ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT,
                        )
                        setBackgroundColor(AndroidColor.parseColor("#FFF7ED"))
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
                            onTelegramDeliveryResult = { orderId, ok, detail ->
                                val quotedId = org.json.JSONObject.quote(orderId)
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
                                    activeJsAlert = JsAlertState(
                                        message = message.orEmpty(),
                                        result = result,
                                    )
                                    return true
                                }
                                return super.onJsAlert(view, url, message, result)
                            }
                        }

                        loadUrl("file:///android_asset/fast_mail_shop.html")
                        webViewRef = this
                    }
                },
            )
        }

        AnimatedVisibility(
            visible = isPageLoading || !minSplashElapsed,
            exit = fadeOut(animationSpec = tween(durationMillis = 420)),
        ) {
            EliteSplashOverlay()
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
                        text = "ELITE ACCESS",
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
                        colors = ButtonDefaults.buttonColors(containerColor = AccentButtonColor),
                        modifier = Modifier.testTag("webview_alert_ok_button"),
                    ) {
                        Text("OK")
                    }
                },
            )
        }
    }
}

@Composable
private fun EliteSplashOverlay() {
    var entered by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { entered = true }

    val logoScale by animateFloatAsState(
        targetValue = if (entered) 1f else 0.84f,
        animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
        label = "splash_logo_scale",
    )
    val logoAlpha by animateFloatAsState(
        targetValue = if (entered) 1f else 0f,
        animationSpec = tween(durationMillis = 450),
        label = "splash_logo_alpha",
    )
    val pulseTransition = rememberInfiniteTransition(label = "splash_glow")
    val glowScale by pulseTransition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "splash_glow_scale",
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFFFFF),
                        Color(0xFFFFF7ED),
                        Color(0xFFE7F2F4),
                    ),
                ),
            )
            .testTag("elite_splash_screen"),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .padding(horizontal = 32.dp)
                .alpha(logoAlpha),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .size(236.dp)
                        .scale(glowScale)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    Color(0x45F97316),
                                    Color(0x18FB923C),
                                    Color.Transparent,
                                ),
                            ),
                        ),
                )
                Image(
                    painter = painterResource(id = R.drawable.img_user_elite_logo),
                    contentDescription = "ELITE ACCESS Logo",
                    modifier = Modifier
                        .size(204.dp)
                        .scale(logoScale)
                        .clip(CircleShape),
                    contentScale = ContentScale.Fit,
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "ELITE ACCESS",
                color = Color(0xFF0F172A),
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.5.sp,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "YOUR TRUSTED DIGITAL PARTNER",
                color = Color(0xFFEA580C),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.8.sp,
            )

            Spacer(modifier = Modifier.height(28.dp))

            LinearProgressIndicator(
                modifier = Modifier
                    .width(176.dp)
                    .height(5.dp)
                    .clip(RoundedCornerShape(50)),
                color = Color(0xFFF97316),
                trackColor = Color(0xFFFED7AA),
                strokeCap = StrokeCap.Round,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Loading store...",
                color = Color(0xFF64748B),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}
