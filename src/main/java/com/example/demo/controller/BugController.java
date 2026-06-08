package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.domain.Bug;
import com.example.demo.service.BugService;

@RestController
@RequestMapping("/api/bugs")
public class BugController {

    private final BugService bugService;

    public BugController(BugService bugService) {
        this.bugService = bugService;
    }

    @GetMapping
    public List<Bug> getAllBugs() {
        return bugService.getAllBugs();
    }

    @GetMapping("/{id}")
    public Bug getBugById(@PathVariable Long id) {
        return bugService.getBugById(id);
    }

    @PostMapping
    public Bug createBug(@RequestBody Bug bug) {
        return bugService.createBug(bug);
    }

    @DeleteMapping("/{id}")
    public Bug deleteBug(@PathVariable Long id) {
        return bugService.deleteBug(id);
    }

    @GetMapping("/project/{projectId}")
    public List<Bug> getByProjectId(@PathVariable Long projectId) {
        return bugService.getByProjectId(projectId);
    }

    @GetMapping("/status/{status}")
    public List<Bug> getByStatus(@PathVariable String status) {
        return bugService.getByStatus(status);
    }

    @GetMapping("/priority/{priority}")
    public List<Bug> getByPriority(@PathVariable String priority) {
        return bugService.getByPriority(priority);
    }
}