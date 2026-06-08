package com.example.demo.service;


import java.util.List;

import com.example.demo.domain.Bug;

public interface BugService {
    List<Bug> getAllBugs();
    Bug getBugById(Long id);
    Bug createBug(Bug bug);
    Bug deleteBug(Long id);
    List<Bug> getByProjectId(Long projectId);
    List<Bug> getByStatus(String status);
    List<Bug> getByPriority(String priority);
}
