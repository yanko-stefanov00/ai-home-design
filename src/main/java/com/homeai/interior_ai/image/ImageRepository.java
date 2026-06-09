package com.homeai.interior_ai.image;

import com.homeai.interior_ai.generation.GeneratedImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ImageRepository extends JpaRepository<GeneratedImage, UUID> {
    List<GeneratedImage> findByJobId(UUID jobId);
}
