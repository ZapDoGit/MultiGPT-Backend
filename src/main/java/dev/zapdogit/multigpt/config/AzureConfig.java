package dev.zapdogit.multigpt.config;

import com.azure.core.credential.AzureKeyCredential;
import com.azure.core.http.HttpHeaderName;
import org.springframework.ai.azure.openai.AzureOpenAiChatOptions;
import org.springframework.ai.model.azure.openai.autoconfigure.AzureOpenAIClientBuilderCustomizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AzureConfig {

    @Value("${spring.ai.azure.openai.endpoint}")
    private String apimEndpoint;

    @Value("${spring.ai.azure.openai.api-key}")
    private String apimApiKey;

    @Value("${multigpt.apim.desenvol}")
    private String apimDesenvol;

    @Value("${multigpt.apim.usuario}")
    private String apimUsuario;

    @Bean
    public AzureOpenAiChatOptions chatOptions() {
        return AzureOpenAiChatOptions.builder()
                .build();
    }

    @Bean
    AzureOpenAIClientBuilderCustomizer customizer() {
        return builder -> builder
                .credential(new AzureKeyCredential(apimApiKey))
                .addPolicy((context, next) -> {
                    context.getHttpRequest()
                            .getHeaders()
                            .set(HttpHeaderName.fromString("api-key"), apimApiKey)
                            .set(HttpHeaderName.fromString("desenvol"), apimDesenvol)
                            .set(HttpHeaderName.fromString("usuario"), apimUsuario);

                    return next.process();
                });
    }
}