package com.homeai.interior_ai.ai;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AIService {

    private final AIClient aiClient;

    public List<String> generate(String imageUrl, String style, int count) {
        String prompt = build(style);
        return aiClient.generate(imageUrl, prompt, count);
    }

    public static String build(String style) {
        return """
        Transform this room into a realistic architectural visualization.
        Style: %s
        Requirements:
        - preserve room geometry
        - realistic furniture
        - realistic lighting
        - premium interior design
        - high-end render quality
        - photorealistic result
        """
                .formatted(style);
    }
}
