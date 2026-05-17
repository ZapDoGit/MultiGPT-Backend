package dev.zapdogit.multigpt.service;

import com.azure.core.credential.TokenRequestContext;
import com.azure.identity.DefaultAzureCredentialBuilder;
import dev.zapdogit.multigpt.dto.ChatRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatClient chatClient;

    public Flux<String> stream(ChatRequest request) {
        String token = new DefaultAzureCredentialBuilder()
                .build()
                .getTokenSync(
                        new TokenRequestContext()
                                .addScopes("https://ai.azure.com/.default")
                )
                .getToken();

        return chatClient
                .prompt()
                .system("Você é um assistente útil e objetivo.")
                .user(request.message())
                .options(
                    OpenAiChatOptions.builder()
                            .httpHeaders(Map.of(
                                    "Authorization", "Bearer " + token,
                                    "api-key", "495e6f3ab2ba4a198b4412f9bac8f27c",
                                    "desenvol", "true",
                                    "usuario", "x048053778107"
                            ))
                        .model("gemini-2.5-flash")
                        .build()
                )
                .stream()
                .content();
    }
}