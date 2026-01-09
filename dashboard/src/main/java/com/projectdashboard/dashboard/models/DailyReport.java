package com.projectdashboard.dashboard.models;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "dailyreport")
public class DailyReport {
    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Long getProjectId() {
		return projectId;
	}

	public void setProjectId(Long projectId) {
		this.projectId = projectId;
	}

	public String getProjectCode() {
		return projectCode;
	}

	public void setProjectCode(String projectCode) {
		this.projectCode = projectCode;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getTodaysProgress() {
		return todaysProgress;
	}

	public void setTodaysProgress(String todaysProgress) {
		this.todaysProgress = todaysProgress;
	}

	public String getOverallProgressSummary() {
		return overallProgressSummary;
	}

	public void setOverallProgressSummary(String overallProgressSummary) {
		this.overallProgressSummary = overallProgressSummary;
	}

	public String getFocusForTheDay() {
		return focusForTheDay;
	}

	public void setFocusForTheDay(String focusForTheDay) {
		this.focusForTheDay = focusForTheDay;
	}

	public String getWhatWillBeNext() {
		return whatWillBeNext;
	}

	public void setWhatWillBeNext(String whatWillBeNext) {
		this.whatWillBeNext = whatWillBeNext;
	}

	public String getRisksAndIssues() {
		return risksAndIssues;
	}

	public void setRisksAndIssues(String risksAndIssues) {
		this.risksAndIssues = risksAndIssues;
	}

	public Date getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Date timestamp) {
		this.timestamp = timestamp;
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // "EOD" or "BOD"

    private Long projectId;
    private String projectCode;
    private String projectName;

    // EOD-specific
    @Column(columnDefinition = "TEXT")
    private String todaysProgress;

    // BOD-specific
    @Column(columnDefinition = "TEXT")
    private String overallProgressSummary;
    @Column(columnDefinition = "TEXT")
    private String focusForTheDay;
    @Column(columnDefinition = "TEXT")
    private String whatWillBeNext;

    // Common
    @Column(columnDefinition = "TEXT")
    private String risksAndIssues;

    @Temporal(TemporalType.TIMESTAMP)
    private Date timestamp;

    // Getters and Setters
}