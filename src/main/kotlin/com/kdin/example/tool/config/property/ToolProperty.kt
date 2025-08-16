package com.kdin.example.tool.config.property

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "kdin.tool")
data class ToolProperty(
    val ollamaUrl: String,
    val model: String,
)
