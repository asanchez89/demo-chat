package net.deltare.demo_chat.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ChatAskRequest {
    @NotEmpty
    @Valid
    private List<ChatMessage> messages = new ArrayList<>();

    // opcional: identifica sesión/hilo de conversación para tu capa de persistencia
    private String sessionId;

    // opcional: modelo específico por request
    private String model;
}