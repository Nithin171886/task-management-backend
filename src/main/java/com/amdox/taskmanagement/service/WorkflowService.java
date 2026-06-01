package com.amdox.taskmanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amdox.taskmanagement.entity.Task;
import com.amdox.taskmanagement.repository.TaskRepository;
import com.amdox.taskmanagement.workflow.WorkflowStatus;

@Service
public class WorkflowService {

    @Autowired
    private TaskRepository taskRepository;

    public Task moveTask(Long taskId, WorkflowStatus newStatus) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        WorkflowStatus current = task.getStatus();

        // ✅ Basic workflow validation

        if (current == WorkflowStatus.DONE) {
            throw new RuntimeException("Completed task cannot move");
        }

        task.setStatus(newStatus);

        return taskRepository.save(task);
    }
}