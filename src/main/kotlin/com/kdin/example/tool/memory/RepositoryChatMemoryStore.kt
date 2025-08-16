package com.kdin.example.tool.memory

import dev.langchain4j.data.message.ChatMessage
import dev.langchain4j.store.memory.chat.ChatMemoryStore

class RepositoryChatMemoryStore : ChatMemoryStore {

    override fun getMessages(memoryId: Any): MutableList<ChatMessage> {
        TODO("Not yet implemented")
    }

    override fun updateMessages(memoryId: Any, messages: MutableList<ChatMessage>) {
        TODO("Not yet implemented")
    }

    override fun deleteMessages(memoryId: Any) {
        TODO("Not yet implemented")
    }

}