package com.test.helloworldcompose.chapter11.screens.conversation

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.mutableStateListOf

class ConversationUiState(
    val conversationUserId: String,
    initialMessages: List<Message>
) {
    private val _messages: MutableList<Message> =
        mutableStateListOf(*initialMessages.toTypedArray())
    val messages: List<Message> = _messages

    fun addMessage(msg: Message) {
        _messages.add(0, msg)
    }
}

@Immutable
data class Message(
    val isUserMe: Boolean,
    val content: String,
    val timestamp: String,
    val image: Int? = null
)