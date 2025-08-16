package com.kdin.example.tool.entity

import dev.langchain4j.data.message.ChatMessage
import java.io.Serializable

class MessageBody(
    val messages: List<ChatMessage>,
) : Serializable {
}