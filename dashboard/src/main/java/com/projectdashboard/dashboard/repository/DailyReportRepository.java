package com.projectdashboard.dashboard.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projectdashboard.dashboard.models.DailyReport;

public interface DailyReportRepository extends JpaRepository<DailyReport, Long> {}