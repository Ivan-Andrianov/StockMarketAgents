package ru.andrianov.orchestrator;

import dev.langchain4j.data.message.TextContent;
import io.a2a.spec.Message;
import io.a2a.spec.Part;
import io.a2a.spec.SendMessageRequest;
import io.a2a.spec.TextPart;
import lombok.experimental.UtilityClass;

import java.util.List;
import java.util.UUID;

import static io.a2a.spec.Message.Role.AGENT;
import static java.util.UUID.randomUUID;
import static org.springframework.util.CollectionUtils.firstElement;

/**
 * Инструменты для работы с A2A протоколом.
 */
@UtilityClass
public class A2aUtils {

    /**
     * Получить {@link TextPart} из {@link SendMessageRequest}.
     *
     * @param request {@link SendMessageRequest}
     * @return текст из {@link TextPart}
     */
    public static String getMessage(SendMessageRequest request) {
        var parts = getParts(request);
        var part = firstElement(parts);
        var textPart = (TextPart) part;
        return textPart.getText();
    }

    /**
     * Получить список {@link Part} (часть контента, передаваемая в запросе) из {@link SendMessageRequest}
     *
     * @param request {@link SendMessageRequest}
     * @return список {@link Part}
     */
    public static List<Part<?>> getParts(SendMessageRequest request) {
        var params = request.getParams();
        var message = params.message();
        return message.getParts();
    }

    public static TextPart getTextPart(String text) {
        return new TextPart(text);
    }

    public static Message createAgentMessage(String message) {
        var part = getTextPart(message);
        var parts = List.<Part<?>>of(part);
        return new Message(AGENT, parts, randomUUID().toString(), null, null, null, null, null);
    }
}
