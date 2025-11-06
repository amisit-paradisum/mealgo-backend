package org.example.ssakssakmeal.jsonConfig

import kotlinx.serialization.json.Json
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class IgnoreJsonParserConfig {
    @Bean
    fun ignoreJsonParser() = Json{ignoreUnknownKeys = true}
}