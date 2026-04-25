package ru.andrianov.orchestrator;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;

/**
 * Компонент для запуска langchain цепочки.
 */
@AiService
public interface OrchestratorAssistant {

    /**
     * Запуск langchain цепочки агента оркестратора.
     *
     * @param message сообщение пользователя.
     * @return ответ от агента.
     */
    @SystemMessage(fromResource = "/prompt/orchestrator.md")
    String chat(String message);
}
