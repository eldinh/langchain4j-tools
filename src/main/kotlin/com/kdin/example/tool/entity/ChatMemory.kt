package com.kdin.example.tool.entity

import java.util.*

class ChatMemory(
    var id: UUID? = null,
    val chatId: UUID,
    var message: MessageBody
)