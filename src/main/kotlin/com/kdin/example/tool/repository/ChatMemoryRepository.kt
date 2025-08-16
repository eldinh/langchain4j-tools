package com.kdin.example.tool.repository

import com.kdin.example.tool.jooq.model.Tables.CHAT_MEMORY
import com.kdin.example.tool.jooq.model.tables.ChatMemory
import org.jooq.DSLContext
import org.springframework.stereotype.Repository

@Repository
class ChatMemoryRepository(
    private val dslContext: DSLContext,
) {

    fun create(chatMemory: com.kdin.example.tool.entity.ChatMemory) {
        dslContext.insertInto(ChatMemory.CHAT_MEMORY)
            .set(CHAT_MEMORY.CHAT_ID, chatMemory.chatId)
            .set(CHAT_MEMORY.MESSAGE, chatMemory.message)
    }
}