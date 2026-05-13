package com.example.llmchatbot

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.llmchatbot.adapter.ChatAdapter
import com.example.llmchatbot.data.AppDatabase
import com.example.llmchatbot.data.ChatRepository
import com.example.llmchatbot.databinding.ActivityChatBinding
import kotlinx.coroutines.launch

class ChatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatBinding
    private lateinit var adapter: ChatAdapter
    private lateinit var repository: ChatRepository
    private lateinit var username: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        username = intent.getStringExtra("username").orEmpty()

        val db = AppDatabase.getDatabase(this)
        repository = ChatRepository(db.chatMessageDao())

        adapter = ChatAdapter(mutableListOf())
        binding.recyclerChat.layoutManager = LinearLayoutManager(this)
        binding.recyclerChat.adapter = adapter

        loadHistory()

        binding.buttonSend.setOnClickListener {
            sendMessage()
        }
    }

    private fun loadHistory() {
        lifecycleScope.launch {
            val history = repository.loadHistory(username)
            adapter.setMessages(history)
            if (history.isNotEmpty()) {
                binding.recyclerChat.scrollToPosition(history.lastIndex)
            } else {
                Toast.makeText(this@ChatActivity, "Welcome $username", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun sendMessage() {
        val text = binding.editMessage.text.toString().trim()
        if (text.isEmpty()) return

        binding.editMessage.text?.clear()

        lifecycleScope.launch {
            val (userMsg, botMsg) = repository.sendMessage(username, text)
            adapter.addMessage(userMsg)
            adapter.addMessage(botMsg)
            binding.recyclerChat.scrollToPosition(adapter.itemCount - 1)
        }
    }
}