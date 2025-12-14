package net.deltare.demo_chat;

import net.deltare.demo_chat.dto.ChatAskRequest;
import net.deltare.demo_chat.dto.ChatMessage;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
class ChatControllerTest {

    private RestTemplate rest = new RestTemplate();

    @Test
    void health_ok() {
        ResponseEntity<String> resp = rest.getForEntity("http://localhost:8080/api/health", String.class);
        assertThat(resp.getBody()).isEqualTo("OK");
    }

    @Test
    void ask_validation() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        ChatAskRequest req = new ChatAskRequest();
        // sin mensajes -> debe fallar validación 400

        ResponseEntity<String> resp = rest.exchange(
                "http://localhost:8080/api/chat/ask", HttpMethod.POST, new HttpEntity<>(req, headers), String.class);
        assertThat(resp.getStatusCode().value()).isEqualTo(400);
    }
}