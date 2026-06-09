package com.homeai.interior_ai.ai;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;

@Primary
@Component
public class MockAIClient implements AIClient
{
    @Override
    public List<String> generate(String imageUrl, String prompt, int count) {
        return List.of(
                "https://picsum.photos/1000/800?1",
                "https://picsum.photos/1000/800?2",
                "https://picsum.photos/1000/800?3",
                "https://picsum.photos/1000/800?4"
        );
    }
}
