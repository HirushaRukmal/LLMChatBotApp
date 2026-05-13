package com.example.llmchatbot.network

import com.example.llmchatbot.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class ChatbotApiService {

    private val client = OkHttpClient()

    suspend fun getReply(userMessage: String): String = withContext(Dispatchers.IO) {
        val apiUrl = BuildConfig.CHAT_API_URL
        val apiKey = BuildConfig.CHAT_API_KEY

        if (apiUrl.contains("YOUR_BACKEND_URL")) {
            return@withContext fallbackReply(userMessage)
        }

        return@withContext try {
            val payload = JSONObject().apply {
                put("message", userMessage)
            }

            val requestBuilder = Request.Builder()
                .url(apiUrl)
                .post(
                    payload.toString().toRequestBody("application/json".toMediaType())
                )

            if (!apiKey.contains("YOUR_API_KEY")) {
                requestBuilder.addHeader("Authorization", "Bearer $apiKey")
            }

            val request = requestBuilder.build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    fallbackReply(userMessage)
                } else {
                    val body = response.body?.string().orEmpty()
                    if (body.isBlank()) {
                        fallbackReply(userMessage)
                    } else {
                        val obj = JSONObject(body)
                        obj.optString("response", fallbackReply(userMessage))
                    }
                }
            }
        } catch (e: Exception) {
            fallbackReply(userMessage)
        }
    }

    private fun fallbackReply(userMessage: String): String {
        val message = userMessage.trim().lowercase()

        return when {
            message == "hi" || message == "hello" || message == "hey" ->
                "Hello! How can I help you today?"

            message.contains("how are you") ->
                "I’m doing well. What would you like help with?"

            message.contains("room") ->
                "Here’s a quick explanation of Room in Android: Room is a persistence library built on top of SQLite. It helps you store local data using entities, DAO interfaces, and a RoomDatabase class."

            message.contains("android") ->
                "Android development usually involves activities or fragments, layouts, data storage, and app lifecycle management. Let me know which part you want help with."

            message.contains("sqlite") ->
                "SQLite is a local database used in Android apps. Room makes it easier to work with SQLite by reducing boilerplate code."

            message.contains("kotlin") ->
                "Kotlin is the modern language officially recommended for Android development. It is concise, safe, and works well with Android Jetpack libraries."

            message.contains("help") ->
                "Sure — I can help with Android, Kotlin, Room, SQLite, UI design, and general study questions."

            else ->
                "That’s interesting. Can you tell me a bit more so I can help properly?"
        }
    }
}