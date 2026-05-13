package com.example.llmchatbot.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ChatMessageDao {

    @Insert
    suspend fun insertMessage(message: ChatMessage)

    @Query("SELECT * FROM chat_messages WHERE username = :username ORDER BY id ASC")
    suspend fun getMessagesForUser(username: String): List<ChatMessage>
}