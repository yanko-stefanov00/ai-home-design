package com.homeai.interior_ai.ai;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/test-ai")
@RequiredArgsConstructor
public class AITestController {

    private final AIClient aiClient;

    @GetMapping
    public List<String> test() {

        return aiClient.generate(
                "https://example.com/room.jpg",
                "modern minimalist interior",
                1
        );
    }
}
