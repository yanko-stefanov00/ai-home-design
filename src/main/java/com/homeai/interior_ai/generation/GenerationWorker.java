package com.homeai.interior_ai.generation;

import com.homeai.interior_ai.ai.AIService;
import com.homeai.interior_ai.image.ImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GenerationWorker {

    private final GenerationRepository generationRepository;
    private final AIService aiService;
    private final ImageRepository imageRepository;

    @Async
    public void processAsync(UUID jobId) {
        GenerationJob job = generationRepository.findById(jobId).orElseThrow();

        job.setStatus(JobStatus.PROCESSING);
        generationRepository.save(job);

        try {
            List<String> images =
                    aiService.generate(job.getImageUrl(), job.getStyle(), 4);

            for (int i = 0; i < images.size(); i++) {
                GeneratedImage img = new GeneratedImage();
                img.setJobId(jobId);
                img.setImageUrl(img.getImageUrl());
                img.setVariantIndex(i);
                imageRepository.save(img);
            }
            job.setStatus(JobStatus.DONE);
        } catch (Exception e) {
            job.setStatus(JobStatus.FAILED);
        }
        generationRepository.save(job);
    }
}
