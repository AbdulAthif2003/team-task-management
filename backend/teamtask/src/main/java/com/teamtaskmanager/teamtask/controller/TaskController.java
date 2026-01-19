package com.teamtaskmanager.teamtask.controller;

import com.teamtaskmanager.teamtask.entity.Task;
import com.teamtaskmanager.teamtask.entity.TaskStatus;
import com.teamtaskmanager.teamtask.entity.Severity;
import com.teamtaskmanager.teamtask.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3000")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // ---------------- BASIC CRUD ----------------

    // CREATE TASK
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    // GET ALL TASKS (non-paginated – optional)
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    // UPDATE TASK
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    // DELETE TASK
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    // ---------------- PAGINATION & SORTING ----------------

    @GetMapping("/paged")
    public Page<Task> getTasksPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "endDate") String sortBy
    ) {
        return taskService.getTasks(page, size, sortBy);
    }

    // ---------------- FILTERING ----------------

    @GetMapping("/filter/status")
    public List<Task> filterByStatus(@RequestParam TaskStatus status) {
        return taskService.getTasksByStatus(status);
    }

    @GetMapping("/filter/severity")
    public List<Task> filterBySeverity(@RequestParam Severity severity) {
        return taskService.getTasksBySeverity(severity);
    }

    @GetMapping("/filter/team")
    public List<Task> filterByTeam(@RequestParam String team) {
        return taskService.getTasksByTeam(team);
    }
    
    @GetMapping("/search")
    public Page<Task> searchTasks(
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) Severity severity,
            @RequestParam(required = false) String team,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "endDate") String sortBy
    ) {
        return taskService.searchTasks(status, severity, team, page, size, sortBy);
    }

}
