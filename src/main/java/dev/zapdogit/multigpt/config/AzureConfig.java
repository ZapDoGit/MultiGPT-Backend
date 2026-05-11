package dev.zapdogit.multigpt.config;

import com.azure.core.credential.TokenRequestContext;
import com.azure.identity.DefaultAzureCredentialBuilder;
import org.springframework.ai.azure.openai.AzureOpenAiChatOptions;
import org.springframework.ai.model.azure.openai.autoconfigure.AzureOpenAIClientBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class AzureConfig {

    @Bean
    public WebClient openAiWebClient() {

        String token = new DefaultAzureCredentialBuilder()
                .build()
                .getTokenSync(
                        new TokenRequestContext()
                                .addScopes("https://ai.azure.com/.default")
                )
                .getToken();

        return WebClient.builder()
                .baseUrl("")
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .defaultHeader("api-key", "")
                .defaultHeader("desenvol", "true")
                .defaultHeader("usuario", "")
                .build();
    }

    @Bean
    public AzureOpenAiChatOptions chatOptions() {
        return AzureOpenAiChatOptions.builder()
                .build();
    }

    @Bean
    AzureOpenAIClientBuilderCustomizer customizer() {
        return builder -> builder
                .addPolicy((context, next) -> {

                    context.getHttpRequest()
                            .getHeaders()
                            .set("api-key", "")
//                            .set("api-key", "")
                            .set("desenvol", "true")
                            .set("usuario", "");

                    return next.process();
                });
    }
}