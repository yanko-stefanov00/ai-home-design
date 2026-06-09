package com.homeai.interior_ai.project;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository repository;

    public Project create(Project project) {
        return repository.save(project);
    }

    public List<Project> getUserById(UUID userId) {
        return repository.findByUserId(userId);
    }
}
