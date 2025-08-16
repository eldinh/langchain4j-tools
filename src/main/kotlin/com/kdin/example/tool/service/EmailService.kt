package com.kdin.example.tool.service

import dev.langchain4j.agent.tool.Tool
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class EmailService {

    @Tool("tool for retrieving a email address by name from the database")
    fun getEmail(name: String): String {
        log.info("Получить почту по имени $name")
        return "joker@mama.com"
    }

    @Tool("tool for sending a plaintext email to the specified address")
    fun sendEmail(address: String, text: String) {
        log.info("Отправка на почту $address. Текст: $text")
    }

    companion object {
        @JvmStatic
        private val log = LoggerFactory.getLogger(this::class.java)
    }
}