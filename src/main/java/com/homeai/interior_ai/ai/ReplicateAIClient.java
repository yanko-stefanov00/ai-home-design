package com.homeai.interior_ai.ai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Component
public class ReplicateAIClient implements AIClient {

    @Value("${replicate.api.key}")
    private String apiKey;

    private final WebClient webClient;

    public ReplicateAIClient() {
        this.webClient = WebClient.builder()
                .baseUrl("https://api.replicate.com/v1")
                .defaultHeader(HttpHeaders.AUTHORIZATION, apiKey)
                .build();
    }

    @Override
    public List<String> generate(String imageUrl, String prompt, int count) {
        Map<String, Object> request = Map.of(
                "version", "stability-ai/sdxl",
                "input", Map.of(
                        "prompt", prompt,
                        "image", imageUrl
                )
        );

        Map response = webClient.post()
                .uri("/predictions")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Map.class)
                .block();
        // simplified extraction (we will improve later)
        Map output = (Map) response.get("output");
        return List.of(output.toString());
    }
}
