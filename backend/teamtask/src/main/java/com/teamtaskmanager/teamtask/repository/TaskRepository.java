package com.teamtaskmanager.teamtask.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.teamtaskmanager.teamtask.entity.Severity;
import com.teamtaskmanager.teamtask.entity.Task;
import com.teamtaskmanager.teamtask.entity.TaskStatus;

public interface TaskRepository extends JpaRepository<Task, Long>,JpaSpecificationExecutor<Task> {

    // Pagination & sorting
    Page<Task> findAll(Pageable pageable);

    // Filtering
    List<Task> findByStatus(TaskStatus status);

    List<Task> findBySeverity(Severity severity);

    List<Task> findByTeam(String team);
}

