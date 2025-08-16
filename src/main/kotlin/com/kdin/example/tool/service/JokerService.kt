package com.kdin.example.tool.service

import dev.langchain4j.agent.tool.Tool
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class JokerService {

    @Tool("Tool to fetch topic-specific jokes from a verified database.")
    fun getJoke(topic: String): List<String> {
        log.info("Тема для шутки : $topic")
        return listOf(
            "Штирлиц долго смотрел сначала в одну точку, потом в другую: «Двоеточие!» — подумал Штирлиц.",
            "Штирлиц безуспешно пытался установить личность: «Личность всё время падала»",
            "Штирлиц всю ночь топил печку: к утру печка утонула"
        )
    }

    companion object {
        @JvmStatic
        private val log = LoggerFactory.getLogger(this::class.java)
    }
}