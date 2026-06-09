package com.homeai.interior_ai.generation;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/generate")
@RequiredArgsConstructor
public class GenerationController {

    private final GenerationService service;

    @PostMapping
    public GenerationJob create(@RequestParam UUID projectId,
                                @RequestParam String imageUrl,
                                @RequestParam String style) {
        return service.createJob(projectId, imageUrl, style);

    }

    @GetMapping("/{id}")
    public GenerationJob get(@PathVariable UUID id) {
        return service.getJob(id);
    }
}
