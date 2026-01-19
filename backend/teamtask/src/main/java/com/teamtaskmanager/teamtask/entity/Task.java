package com.teamtaskmanager.teamtask.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Core details
    @Column(nullable = false)
    private String taskName;

    @Column(length = 1000)
    private String description;

    // Dates
    private LocalDate startDate;
    private LocalDate endDate;

    // Organization structure
    private String team;
    private String subTeam;

    // Progress & tracking
    private int progress; // 0 - 100

    @Enumerated(EnumType.STRING)
    private TaskStatus status; // TODO, IN_PROGRESS, BLOCKED, COMPLETED

    @Enumerated(EnumType.STRING)
    private Severity severity; // LOW, MEDIUM, HIGH, CRITICAL

    // Assignment
    @ManyToOne
    @JoinColumn(name = "assigned_to")
    private User assignedTo;

    // Remarks
    private String remarks;

    public Task() {}

    // ---------- GETTERS & SETTERS ----------

    public Long getId() {
        return id;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public String getSubTeam() {
        return subTeam;
    }

    public void setSubTeam(String subTeam) {
        this.subTeam = subTeam;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public Severity getSeverity() {
        return severity;
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    public User getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(User assignedTo) {
        this.assignedTo = assignedTo;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    // ---------- DERIVED FIELD (NO DB COLUMN) ----------
    @Transient
    public boolean isOnTime() {
        return endDate == null || !endDate.isBefore(LocalDate.now());
    }
}
