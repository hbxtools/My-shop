package com.example.data

import android.content.Context
import android.content.Intent
import android.webkit.JavascriptInterface
import androidx.core.content.FileProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import okhttp3.FormBody
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.util.concurrent.TimeUnit

object ShopStoreRepository {
    private const val PREFS_NAME = "voltmail_shared_store"
    private const val KEY_STORE_JSON = "store_state_json"

    @Synchronized
    fun loadState(context: Context): String {
        val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_STORE_JSON, "") ?: ""
    }

    @Synchronized
    fun saveState(context: Context, json: String) {
        val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_STORE_JSON, json).apply()
    }

    @Synchronized
    fun clearState(context: Context) {
        val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().remove(KEY_STORE_JSON).apply()
    }
}

class WebAppBridge(
    private val context: Context,
    private val onCanGoBackChanged: (Boolean) -> Unit,
    private val onTelegramDeliveryResult: (orderId: String, success: Boolean, detail: String) -> Unit = { _, _, _ -> },
) {
    private val ioScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(12, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    @JavascriptInterface
    fun setCanGoBack(canGoBack: Boolean) {
        onCanGoBackChanged(canGoBack)
    }

    @JavascriptInterface
    fun loadStoreState(): String {
        return ShopStoreRepository.loadState(context)
    }

    @JavascriptInterface
    fun saveStoreState(json: String) {
        ShopStoreRepository.saveState(context, json)
    }

    @JavascriptInterface
    fun resetStoreState() {
        ShopStoreRepository.clearState(context)
    }

    @JavascriptInterface
    fun shareOrderFile(fileName: String, content: String): Boolean {
        return try {
            val safeName = fileName.replace(Regex("[^a-zA-Z0-9._-]"), "_")
            val dir = File(context.cacheDir, "deliveries").apply { mkdirs() }
            val outFile = File(dir, safeName)
            outFile.writeText(content, Charsets.UTF_8)

            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                outFile,
            )
            val mimeType = if (safeName.endsWith(".csv", ignoreCase = true)) "text/csv" else "text/plain"
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = mimeType
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, safeName)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            val chooser = Intent.createChooser(sendIntent, "Send or Save $safeName").apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(chooser)
            true
        } catch (_: Exception) {
            false
        }
    }

    @JavascriptInterface
    fun sendTelegramDelivery(
        orderId: String,
        botToken: String,
        chatId: String,
        fileName: String,
        fileContent: String,
        caption: String,
    ) {
        val cleanToken = botToken.trim()
        val cleanChatId = chatId.trim()
        if (cleanToken.isEmpty() || cleanChatId.isEmpty()) {
            onTelegramDeliveryResult(orderId, false, "Telegram Bot Token or Chat ID not configured")
            return
        }

        ioScope.launch {
            try {
                val safeName = fileName.replace(Regex("[^a-zA-Z0-9._-]"), "_")
                val mediaType = if (safeName.endsWith(".csv", ignoreCase = true)) {
                    "text/csv; charset=utf-8".toMediaType()
                } else {
                    "text/plain; charset=utf-8".toMediaType()
                }
                val body = MultipartBody.Builder()
                    .setType(MultipartBody.FORM)
                    .addFormDataPart("chat_id", cleanChatId)
                    .addFormDataPart("caption", caption)
                    .addFormDataPart(
                        "document",
                        safeName,
                        fileContent.toByteArray(Charsets.UTF_8).toRequestBody(mediaType),
                    )
                    .build()

                val request = Request.Builder()
                    .url("https://api.telegram.org/bot$cleanToken/sendDocument")
                    .post(body)
                    .build()

                httpClient.newCall(request).execute().use { resp ->
                    if (resp.isSuccessful) {
                        onTelegramDeliveryResult(orderId, true, "Delivered to Telegram")
                    } else {
                        onTelegramDeliveryResult(orderId, false, "Telegram HTTP ${resp.code}")
                    }
                }
            } catch (e: Exception) {
                onTelegramDeliveryResult(orderId, false, e.message ?: "Network error")
            }
        }
    }

    @JavascriptInterface
    fun sendTelegramMessage(
        refId: String,
        botToken: String,
        chatId: String,
        text: String,
    ) {
        val cleanToken = botToken.trim()
        val cleanChatId = chatId.trim()
        if (cleanToken.isEmpty() || cleanChatId.isEmpty()) {
            onTelegramDeliveryResult(refId, false, "Telegram Bot Token or Chat ID not configured")
            return
        }

        ioScope.launch {
            try {
                val formBody = FormBody.Builder()
                    .add("chat_id", cleanChatId)
                    .add("text", text)
                    .build()
                val request = Request.Builder()
                    .url("https://api.telegram.org/bot$cleanToken/sendMessage")
                    .post(formBody)
                    .build()

                httpClient.newCall(request).execute().use { resp ->
                    if (resp.isSuccessful) {
                        onTelegramDeliveryResult(refId, true, "Sent to Telegram")
                    } else {
                        onTelegramDeliveryResult(refId, false, "Telegram HTTP ${resp.code}")
                    }
                }
            } catch (e: Exception) {
                onTelegramDeliveryResult(refId, false, e.message ?: "Network error")
            }
        }
    }
}
