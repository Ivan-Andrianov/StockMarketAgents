package ru.andrianov.orchestrator;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Конфигурация агента оркестратора.
 */
@Configuration
public class OrchestratorConfiguration {

    /**
     * Реализация {@link ChatModel} для взаимодействия с LLM Ollama.
     *
     * @return {@link ChatModel}
     */
    @Bean
    public ChatModel ollama() {
        return OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3:latest")
                .build();
    }
}
