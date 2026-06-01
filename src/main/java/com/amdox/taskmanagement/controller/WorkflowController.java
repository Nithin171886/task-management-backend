package com.amdox.taskmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.amdox.taskmanagement.entity.Task;
import com.amdox.taskmanagement.service.WorkflowService;
import com.amdox.taskmanagement.workflow.WorkflowStatus;

@RestController
@RequestMapping("/api/workflow")
public class WorkflowController {

    @Autowired
    private WorkflowService workflowService;

    @PutMapping("/{taskId}")
    public Task moveTask(
            @PathVariable Long taskId,
            @RequestParam WorkflowStatus status
    ) {

        return workflowService.moveTask(taskId, status);
    }
}