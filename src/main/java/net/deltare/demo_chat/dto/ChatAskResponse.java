package net.deltare.demo_chat.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatAskResponse {
    private String sessionId;
    private String model;
    private String content; // texto devuelto por el assistant
    private String finishReason;
}