package net.deltare.demo_chat.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.deltare.demo_chat.config.OpenAIProperties;
import net.deltare.demo_chat.dto.ChatAskRequest;
import net.deltare.demo_chat.dto.ChatAskResponse;
import net.deltare.demo_chat.dto.ChatMessage;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class OpenAIChatClient {

    private final WebClient openAIWebClient;
    private final OpenAIProperties props;

    public Mono<ChatAskResponse> chatCompletions(ChatAskRequest req) {
        String model = (req.getModel() != null && !req.getModel().isBlank()) ? req.getModel() : props.getModel();

        // Construimos el payload compatible con /v1/chat/completions
        Map<String, Object> payload = new HashMap<>();
        payload.put("model", model);
        payload.put("temperature", 0.2);
        payload.put("stream", false);

        // Adaptamos nuestros mensajes
        List<Map<String, String>> messages = req.getMessages().stream()
                .map(m -> Map.of("role", m.getRole(), "content", m.getContent()))
                .toList();
        payload.put("messages", messages);

        return openAIWebClient.post()
                .uri("/chat/completions")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(payload))
                .retrieve()
                .bodyToMono(Map.class)
                .map(body -> {
                    // parseo mínimo del response estándar de OpenAI
                    Map<String, Object> choice0 = ((List<Map<String, Object>>) body.get("choices")).get(0);
                    Map<String, Object> message = (Map<String, Object>) choice0.get("message");
                    String content = (String) message.get("content");
                    String finishReason = (String) choice0.get("finish_reason");
                    String usedModel = (String) body.get("model");
                    return new ChatAskResponse(req.getSessionId(), usedModel, content, finishReason);
                });
    }
}
