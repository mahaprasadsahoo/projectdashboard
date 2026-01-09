package com.projectdashboard.dashboard.security.services;


import java.util.List;
import java.util.Optional;

import com.projectdashboard.dashboard.models.*;

public interface ProjectService {
    List<Project> getAllProjects();
    Optional<Project> fetchById(Long id);
    Project save(Project p);
    void delete(Long id);
}
