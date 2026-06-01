package com.amdox.taskmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.amdox.taskmanagement.entity.Task;
import com.amdox.taskmanagement.service.BacklogService;

@RestController
@RequestMapping("/api/backlog")
public class BacklogController {

    @Autowired
    private BacklogService backlogService;

    // ✅ Get backlog tasks
    @GetMapping
    public List<Task> getBacklogTasks() {
        return backlogService.getBacklogTasks();
    }

    // ✅ Move task to sprint
    @PutMapping("/{taskId}/sprint/{sprintId}")
    public Task moveTaskToSprint(
            @PathVariable Long taskId,
            @PathVariable Long sprintId
    ) {

        return backlogService.moveTaskToSprint(taskId, sprintId);
    }
}