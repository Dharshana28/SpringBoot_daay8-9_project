package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.domain.Bug;
import com.example.demo.repository.BugRepository;

@Service
public class BugServiceImpl implements BugService{
    @Autowired
    private BugRepository bugRepository;

    @Override
    public List<Bug> getAllBugs(){
        return bugRepository.findAll();
    }

    @Override
    public Bug getBugById(Long id){
        return bugRepository.findById(id).orElse(null);
    }

    @Override
    public Bug createBug(Bug bug){
        return bugRepository.save(bug);
    }

    @Override
    public Bug deleteBug (Long id){
        Bug bug = getBugById(id);
        bugRepository.delete(bug);
        return bug;
    }

    @Override
    public List<Bug> getByProjectId(Long projectId) {
        return bugRepository.findByProjectId(projectId);
    }

    @Override
    public List<Bug> getByStatus(String status) {
        return bugRepository.findByStatus(status);
    }

    @Override
    public List<Bug> getByPriority(String priority) {
        return bugRepository.findByPriority(priority);
    }
}
