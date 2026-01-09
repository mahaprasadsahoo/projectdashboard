package com.projectdashboard.dashboard.controllers;

import org.springframework.web.bind.annotation.*;

import com.projectdashboard.dashboard.models.DailyReport;
import com.projectdashboard.dashboard.repository.DailyReportRepository;

import java.util.List;


@RestController
@RequestMapping("/api/reports")
@CrossOrigin("*")
public class DailyReportController {
    private final DailyReportRepository repo;

    public DailyReportController(DailyReportRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<DailyReport> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public DailyReport create(@RequestBody DailyReport report) {
        report.setTimestamp(new java.util.Date());
        return repo.save(report);
    }

    @PutMapping("/{id}")
    public DailyReport update(@PathVariable Long id, @RequestBody DailyReport updated) {
        return repo.findById(id).map(r -> {
            r.setType(updated.getType());
            r.setProjectId(updated.getProjectId());
            r.setProjectCode(updated.getProjectCode());
            r.setProjectName(updated.getProjectName());
            r.setRisksAndIssues(updated.getRisksAndIssues());
            r.setTodaysProgress(updated.getTodaysProgress());
            r.setOverallProgressSummary(updated.getOverallProgressSummary());
            r.setFocusForTheDay(updated.getFocusForTheDay());
            r.setWhatWillBeNext(updated.getWhatWillBeNext());
            r.setTimestamp(new java.util.Date());
            return repo.save(r);
        }).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
