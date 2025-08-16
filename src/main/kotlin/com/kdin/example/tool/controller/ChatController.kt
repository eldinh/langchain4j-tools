package com.kdin.example.tool.controller

import com.kdin.example.tool.ai.OllamaAiService
import com.kdin.example.tool.dto.UserPrompt
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import java.util.Collections
import java.util.stream.Collectors
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt

@RestController
class ChatController(
    private val ollamaAiService: OllamaAiService
) {

    @PostMapping(produces = [MediaType.APPLICATION_JSON_VALUE])
    fun handleUserPrompt(@RequestBody userPrompt: UserPrompt): Mono<String> {
        return ollamaAiService.chat(userPrompt.prompt).collect(Collectors.joining())
    }

}