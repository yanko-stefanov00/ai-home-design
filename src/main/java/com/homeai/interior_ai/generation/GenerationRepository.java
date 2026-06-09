package com.homeai.interior_ai.generation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface GenerationRepository extends JpaRepository<GenerationJob, UUID> {

}
