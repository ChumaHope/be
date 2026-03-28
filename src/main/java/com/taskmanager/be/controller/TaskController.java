package com.taskmanager.be.controller;

import com.taskmanager.be.entity.Task;
import com.taskmanager.be.service.TaskService;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3000")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // GET /api/tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    // POST /api/tasks
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Task created successfully");
        response.put("data", task);
        return taskService.createTask(task);
    }

    // PUT /api/tasks/{id}
    @PutMapping("/{id}")
    public Task toggleTask(@PathVariable Long id) {
        return taskService.toggleTask(id);
    }

    // DELETE /api/tasks/{id}
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
}