package net.deltare.demo_chat.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.deltare.demo_chat.dto.ChatAskRequest;
import net.deltare.demo_chat.dto.ChatAskResponse;
import net.deltare.demo_chat.service.ChatService;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Validated
public class ChatController {

    private final ChatService chatService;

    @GetMapping(value = "/health", produces = MediaType.TEXT_PLAIN_VALUE)
    public String health() {
        return "OK";
    }

    @PostMapping(value = "/chat/ask", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ChatAskResponse> ask(@Valid @RequestBody ChatAskRequest req) {
        return chatService.ask(req);
    }
}