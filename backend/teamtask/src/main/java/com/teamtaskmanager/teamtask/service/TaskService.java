package com.teamtaskmanager.teamtask.service;

import com.teamtaskmanager.teamtask.entity.Task;
import com.teamtaskmanager.teamtask.entity.TaskStatus;
import com.teamtaskmanager.teamtask.entity.Severity;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TaskService {

    Task createTask(Task task);

    List<Task> getAllTasks();

    Task updateTask(Long id, Task task);

    void deleteTask(Long id);

    // Pagination & Sorting
    Page<Task> getTasks(int page, int size, String sortBy);

    // Filtering
    List<Task> getTasksByStatus(TaskStatus status);

    List<Task> getTasksBySeverity(Severity severity);

    List<Task> getTasksByTeam(String team);
    
    Page<Task> searchTasks(
    	    TaskStatus status,
    	    Severity severity,
    	    String team,
    	    int page,
    	    int size,
    	    String sortBy
    	);
}
