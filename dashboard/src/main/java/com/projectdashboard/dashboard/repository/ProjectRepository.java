package com.projectdashboard.dashboard.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.projectdashboard.dashboard.models.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
}