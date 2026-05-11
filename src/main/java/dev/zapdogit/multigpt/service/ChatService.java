package dev.zapdogit.multigpt.service;


import dev.zapdogit.multigpt.dto.ChatRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.azure.openai.AzureOpenAiChatOptions;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ChatService {


    private final ChatClient chatClient;
    private final WebClient openAiWebClient;

    public Flux<String> chat(String prompt) {

        Map<String, Object> systemMessage = Map.of(
                "type", "message",
                "role", "system",
                "content", "Você é um assistente útil."
        );

        Map<String, Object> userMessage = Map.of(
                "type", "message",
                "role", "user",
                "content", List.of(
                        Map.of(
                                "type", "input_text",
                                "text", prompt
                        )
                )
        );

        Map<String, Object> body = Map.of(
                "model", "gpt-4o",
                "stream", true,
                "temperature", 0.0,
                "max_output_tokens", 16384,
                "input", List.of(systemMessage, userMessage),
                "tools", List.of()
        );

        return openAiWebClient.post()
                .uri("/openai/responses?api-version=2025-11-15-preview")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.TEXT_EVENT_STREAM)
                .bodyValue(body)
                .retrieve()
                .bodyToFlux(String.class);
    }

    public Flux<String> stream(ChatRequest request) {

        return chatClient
                .prompt()
                .system("Você é um assistente útil e objetivo.")
                .user(request.message())
                .options(                    AzureOpenAiChatOptions.builder()
                        .deploymentName("gpt-5.2")
                        .build())
                .stream()
                .content();
    }
}