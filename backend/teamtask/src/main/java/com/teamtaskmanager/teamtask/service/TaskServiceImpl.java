package com.teamtaskmanager.teamtask.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.teamtaskmanager.teamtask.entity.Severity;
import com.teamtaskmanager.teamtask.entity.Task;
import com.teamtaskmanager.teamtask.entity.TaskSpecification;
import com.teamtaskmanager.teamtask.entity.TaskStatus;
import com.teamtaskmanager.teamtask.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task updateTask(Long id, Task updatedTask) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        existingTask.setTaskName(updatedTask.getTaskName());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setStartDate(updatedTask.getStartDate());
        existingTask.setEndDate(updatedTask.getEndDate());
        existingTask.setTeam(updatedTask.getTeam());
        existingTask.setSubTeam(updatedTask.getSubTeam());
        existingTask.setProgress(updatedTask.getProgress());
        existingTask.setStatus(updatedTask.getStatus());
        existingTask.setSeverity(updatedTask.getSeverity());
        existingTask.setAssignedTo(updatedTask.getAssignedTo());
        existingTask.setRemarks(updatedTask.getRemarks());

        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    // -------- Pagination & Sorting --------
    @Override
    public Page<Task> getTasks(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return taskRepository.findAll(pageable);
    }

    // -------- Filtering --------
    @Override
    public List<Task> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    @Override
    public List<Task> getTasksBySeverity(Severity severity) {
        return taskRepository.findBySeverity(severity);
    }

    @Override
    public List<Task> getTasksByTeam(String team) {
        return taskRepository.findByTeam(team);
    }
    
    @Override
    public Page<Task> searchTasks(
            TaskStatus status,
            Severity severity,
            String team,
            int page,
            int size,
            String sortBy) {

        Specification<Task> spec =
                Specification.where(TaskSpecification.hasStatus(status))
                        .and(TaskSpecification.hasSeverity(severity))
                        .and(TaskSpecification.hasTeam(team));

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        return taskRepository.findAll(spec, pageable);
    }

}
