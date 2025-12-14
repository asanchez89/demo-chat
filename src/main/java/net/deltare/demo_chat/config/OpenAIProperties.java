package net.deltare.demo_chat.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import lombok.Data;

@Data
@Component
@ConfigurationProperties(prefix = "openai")
public class OpenAIProperties {
    private String baseUrl;
    private String apiKey;
    private String model;
    private int timeoutMs = 30000;
}