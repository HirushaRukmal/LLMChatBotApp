package com.example.llmchatbot.data

import com.example.llmchatbot.network.ChatbotApiService
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ChatRepository(
    private val dao: ChatMessageDao,
    private val apiService: ChatbotApiService = ChatbotApiService()
) {

    private fun currentTimestamp(): String {
        return SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault()).format(Date())
    }

    suspend fun loadHistory(username: String): List<ChatMessage> {
        return dao.getMessagesForUser(username)
    }

    suspend fun sendMessage(username: String, text: String): Pair<ChatMessage, ChatMessage> {
        val userMessage = ChatMessage(
            username = username,
            message = text,
            sender = "user",
            timestamp = currentTimestamp()
        )
        dao.insertMessage(userMessage)

        val botReplyText = apiService.getReply(text)
        val botMessage = ChatMessage(
            username = username,
            message = botReplyText,
            sender = "bot",
            timestamp = currentTimestamp()
        )
        dao.insertMessage(botMessage)

        return Pair(userMessage, botMessage)
    }
}