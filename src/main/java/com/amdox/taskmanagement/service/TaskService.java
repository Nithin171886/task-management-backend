package com.amdox.taskmanagement.service;

import java.util.List;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amdox.taskmanagement.entity.Task;
import com.amdox.taskmanagement.entity.User;
import com.amdox.taskmanagement.repository.TaskRepository;
import com.amdox.taskmanagement.repository.UserRepository;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    // Create Task
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // Create Task for specific User
    public Task createTaskForUser(Long userId, Task task) {

        User user = userRepository.findById(userId).orElse(null);

        if (user != null) {
            task.setUser(user);
            return taskRepository.save(task);
        }

        return null;
    }

    // Get All Tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Get Tasks by User
    public List<Task> getTasksByUser(Long userId) {
        return taskRepository.findByUserId(userId);
    }

    // Get Task by ID
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElse(null);
    }

    // Get Tasks by Status
    public List<Task> getTasksByStatus(String status) {
        return taskRepository.findByStatus(status);
    }

    // Get Tasks Due Today
    public List<Task> getTasksDueToday() {
        return taskRepository.findByDeadline(LocalDate.now());
    }

    // Task Progress Report
    public Map<String, Long> getTaskReport() {

        long totalTasks = taskRepository.count();
        long completedTasks = taskRepository.countByStatus("Completed");
        long pendingTasks = taskRepository.countByStatus("Pending");

        Map<String, Long> report = new HashMap<>();

        report.put("totalTasks", totalTasks);
        report.put("completedTasks", completedTasks);
        report.put("pendingTasks", pendingTasks);

        return report;
    }

    // Delete Task
    public String deleteTask(Long id) {
        taskRepository.deleteById(id);
        return "Task Deleted Successfully";
    }

    // Update Task
    public Task updateTask(Long id, Task updatedTask) {

        Task task = taskRepository.findById(id).orElse(null);

        if (task != null) {

            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setStatus(updatedTask.getStatus());
            task.setPriority(updatedTask.getPriority());
            task.setDeadline(updatedTask.getDeadline());

            return taskRepository.save(task);
        }

        return null;
    }
}