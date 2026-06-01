package com.amdox.taskmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amdox.taskmanagement.entity.Sprint;
import com.amdox.taskmanagement.entity.Task;
import com.amdox.taskmanagement.repository.SprintRepository;
import com.amdox.taskmanagement.repository.TaskRepository;

@Service
public class BacklogService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private SprintRepository sprintRepository;

    // ✅ Get backlog tasks
    public List<Task> getBacklogTasks() {
        return taskRepository.findBySprintIsNull();
    }

    // ✅ Move backlog task to sprint
    public Task moveTaskToSprint(Long taskId, Long sprintId) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint not found"));

        task.setSprint(sprint);

        return taskRepository.save(task);
    }
}