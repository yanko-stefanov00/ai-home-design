package com.homeai.interior_ai.generation;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor
public class GeneratedImage {

    @Id
    @GeneratedValue
    private UUID id;
    private UUID jobId;
    private String imageUrl;
    private int variantIndex;
}
