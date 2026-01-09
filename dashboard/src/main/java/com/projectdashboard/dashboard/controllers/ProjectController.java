package com.projectdashboard.dashboard.controllers;


import org.springframework.security.access.prepost.PreAuthorize;

//@PreAuthorize("hasRole('ADMIN')")

import org.springframework.web.bind.annotation.*;

import com.projectdashboard.dashboard.models.Project;
import com.projectdashboard.dashboard.repository.ProjectRepository;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {

    private final ProjectRepository projectRepository;

    public ProjectController(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @GetMapping
    
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Project createProject(@RequestBody Project project) {
        return projectRepository.save(project);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Project updateProject(@PathVariable Long id, @RequestBody Project updatedProject) {
        return projectRepository.findById(id).map(project -> {
            project.setProjectcode(updatedProject.getProjectcode());
            project.setProjectname(updatedProject.getProjectname());
            project.setProjectstatus(updatedProject.getProjectstatus());
            project.setDescription(updatedProject.getDescription());
            project.setCreate_date(updatedProject.getCreate_date());
            project.setUpdate_date(updatedProject.getUpdate_date());
            project.setEnd_date(updatedProject.getEnd_date());
            return projectRepository.save(project);
        }).orElseThrow(() -> new RuntimeException("Project not found"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteProject(@PathVariable Long id) {
        projectRepository.deleteById(id);
    }
}
