package dev.zapdogit.multigpt.service;

import dev.zapdogit.multigpt.dto.ChatRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatClient chatClient;

    public Flux<String> stream(ChatRequest request) {
        return chatClient
                .prompt()
                .system("Você é um assistente útil e objetivo.")
                .user(request.message())
                .options(
                    OpenAiChatOptions.builder()
                        .model(request.model())
                        .build()
                )
                .stream()
                .content();
    }
}