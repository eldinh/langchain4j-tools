package com.kdin.example.tool.config

import com.kdin.example.tool.config.property.ToolProperty
import dev.langchain4j.model.chat.StreamingChatModel
import dev.langchain4j.model.ollama.OllamaStreamingChatModel
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.time.Duration

@Configuration
class Config(
    private val property: ToolProperty
) {

    @Bean
    fun ollamaContextModel(): StreamingChatModel {
        return OllamaStreamingChatModel.builder()
            .baseUrl(property.ollamaUrl)
            .temperature(0.0)
            .logRequests(true)
            .logResponses(true)
            .timeout(Duration.ofSeconds(60))
            .modelName(property.model)
            .build()
    }
}