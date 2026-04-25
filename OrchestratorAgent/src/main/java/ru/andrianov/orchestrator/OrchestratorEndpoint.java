package ru.andrianov.orchestrator;

import io.a2a.spec.SendMessageRequest;
import io.a2a.spec.SendMessageResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер для обработки запросов к агенту.
 */
@Slf4j
@RestController
@RequiredArgsConstructor
public class OrchestratorEndpoint {

    private final A2aService a2aService;

    /**
     * Обработчик A2A запроса от пользователя.
     *
     * @param request запрос
     * @return ответ на запрос
     */
    @PostMapping("/a2a")
    public SendMessageResponse handle(@RequestBody SendMessageRequest request) {
        log.info("Получен запрос на обработку: request={}", request);
        var response = a2aService.handle(request);
        var requestId = request.getId();
        log.info("Получен ответ на запрос: requestId={}, response={}", requestId, response);
        return response;
    }
}
