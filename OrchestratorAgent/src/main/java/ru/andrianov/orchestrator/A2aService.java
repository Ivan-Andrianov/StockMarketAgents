package ru.andrianov.orchestrator;

import io.a2a.spec.Message;
import io.a2a.spec.MessageSendParams;
import io.a2a.spec.SendMessageRequest;
import io.a2a.spec.SendMessageResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import static io.a2a.spec.Message.Role.AGENT;
import static ru.andrianov.orchestrator.A2aUtils.createAgentMessage;
import static ru.andrianov.orchestrator.A2aUtils.getMessage;

@Slf4j
@Service
@RequiredArgsConstructor
public class A2aService {

    private final LangChainService langChainService;

    /**
     * Обработать A2A запрос.
     *
     * @param request A2A запрос.
     * @return A2A ответ.
     */
    public SendMessageResponse handle(SendMessageRequest request) {
        log.info("Обработка A2A запроса: request={}", request);

        var requestId = request.getId();
        var question = getMessage(request);
        var answer = langChainService.chat(question);
        return new SendMessageResponse(requestId, createAgentMessage(answer));
    }
}
