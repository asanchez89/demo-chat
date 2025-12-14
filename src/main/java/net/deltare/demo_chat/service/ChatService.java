package net.deltare.demo_chat.service;

import lombok.RequiredArgsConstructor;
import net.deltare.demo_chat.dto.ChatAskRequest;
import net.deltare.demo_chat.dto.ChatAskResponse;
import net.deltare.demo_chat.dto.ChatMessage;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final OpenAIChatClient openAIChatClient;

    private static final String SYSTEM_PROMPT = "Eres un asistente especializado en reaseguros. Responde de forma concisa."
            + " Cuando te pidan SQL, genera solo SELECT parametrizados, sin DML ni DDL.";

    public Mono<ChatAskResponse> ask(ChatAskRequest req) {
        // Inyectamos un system prompt si el cliente no lo envió
        boolean hasSystem = req.getMessages().stream().anyMatch(m -> "system".equalsIgnoreCase(m.getRole()));
        if (!hasSystem) {
            List<ChatMessage> withSystem = new ArrayList<>();
            withSystem.add(new ChatMessage("system", SYSTEM_PROMPT));
            withSystem.addAll(req.getMessages());
            req.setMessages(withSystem);
        }
        return openAIChatClient.chatCompletions(req);
    }
}