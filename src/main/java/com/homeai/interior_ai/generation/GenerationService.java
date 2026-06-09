package com.homeai.interior_ai.generation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GenerationService {

    private final GenerationRepository repo;
    private final GenerationWorker worker;

    public GenerationJob createJob(UUID projectId, String imageUrl, String style) {
        GenerationJob job = new GenerationJob();
        job.setProjectId(projectId);
        job.setImageUrl(imageUrl);
        job.setStyle(style);
        job.setStatus(JobStatus.PENDING);
        job.setCreatedAt(LocalDateTime.now());
        repo.save(job);
        worker.processAsync(job.getId());

        return job;
    }

    public GenerationJob getJob(UUID id) {
        return repo.findById(id).orElseThrow();
    }
}
