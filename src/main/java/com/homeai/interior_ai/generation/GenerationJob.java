package com.homeai.interior_ai.generation;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor
public class GenerationJob {

    @Id
    @GeneratedValue
    private UUID id;
    private UUID projectId;
    private String imageUrl;
    private String style;

    @Enumerated(EnumType.STRING)
    private JobStatus status;

    private LocalDateTime createdAt;
}
