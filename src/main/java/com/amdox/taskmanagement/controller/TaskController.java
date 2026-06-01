package com.amdox.taskmanagement.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.amdox.taskmanagement.entity.Task;
import com.amdox.taskmanagement.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    // Create Task for User
    @PostMapping("/user/{userId}")
    public Task createTaskForUser(@PathVariable("userId") Long userId, @RequestBody Task task) {
        return taskService.createTaskForUser(userId, task);
    }

    // Get All Tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    // Get Tasks by User
    @GetMapping("/user/{userId}")
    public List<Task> getTasksByUser(@PathVariable("userId") Long userId) {
        return taskService.getTasksByUser(userId);
    }

    // Get Tasks by Status
    @GetMapping("/status/{status}")
    public List<Task> getTasksByStatus(@PathVariable("status") String status) {
        return taskService.getTasksByStatus(status);
    }

    // Get Tasks Due Today
    @GetMapping("/deadline/today")
    public List<Task> getTasksDueToday() {
        return taskService.getTasksDueToday();
    }

    // Task Report
    @GetMapping("/report")
    public Map<String, Long> getTaskReport() {
        return taskService.getTaskReport();
    }

    // Get Task By ID
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable("id") Long id) {
        return taskService.getTaskById(id);
    }

    // Update Task
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable("id") Long id, @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    // Delete Task
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable("id") Long id) {
        return taskService.deleteTask(id);
    }
}