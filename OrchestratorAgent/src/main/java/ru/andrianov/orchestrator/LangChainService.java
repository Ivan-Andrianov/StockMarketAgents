package ru.andrianov.orchestrator;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Сервис для работы с LangChain цепочками.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class LangChainService {

    private final OrchestratorAssistant assistant;

    /**
     * Запуск LangChain цепочки агента оркестратора.
     *
     * @param question вопрос пользователя.
     * @return ответ от LLM.
     */
    public String chat(String question) {
        log.info("Запуск LangChain цепочки для агента оркестратора: message={}", question);
        var answer = assistant.chat(question);
        log.info("Финальный ответ на вопрос пользователя: question={}, answer={}", question, answer);
        return answer;
    }
}
