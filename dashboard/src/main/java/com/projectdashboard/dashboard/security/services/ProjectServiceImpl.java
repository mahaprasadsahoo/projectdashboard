package com.projectdashboard.dashboard.security.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projectdashboard.dashboard.models.Project;
import com.projectdashboard.dashboard.repository.ProjectRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }
    
    @Override public Optional<Project> fetchById(Long id) 
    { 
    	return projectRepository.findById(id); 
    	}
    @Override public Project save(Project p) 
    { 
    	return projectRepository.save(p);
    }
    @Override public void delete(Long id) { 
    	projectRepository.deleteById(id); 
    	}
}
