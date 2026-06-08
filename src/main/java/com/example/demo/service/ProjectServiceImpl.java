package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.domain.Project;
import com.example.demo.repository.ProjectRepository;

public class ProjectServiceImpl implements ProjectService{
    @Autowired
    private ProjectRepository projectRepo;

    @Override
    public List <Project> getAllProject() {
        return projectRepo. findAll(); }

    @Override
    public Project getProjectById(Long id) {
        return projectRepo. findById(id).orElse(null); }

    @Override
    public Project createProject (Project project) {
        return projectRepo.save(project);
    }
}
