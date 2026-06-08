package com.example.demo.service;

import java.util.List;

import com.example.demo.domain.Project;

public interface ProjectService {
    List<Project> getAllProject();
    Project getProjectById(Long id);
    Project createProject(Project project);
}
