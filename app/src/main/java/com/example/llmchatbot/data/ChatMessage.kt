package com.example.llmchatbot.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chat_messages")
data class ChatMessage(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val username: String,
    val message: String,
    val sender: String,
    val timestamp: String
)