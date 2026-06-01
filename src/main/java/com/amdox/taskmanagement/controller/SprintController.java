package com.amdox.taskmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.amdox.taskmanagement.entity.Sprint;
import com.amdox.taskmanagement.entity.Task;
import com.amdox.taskmanagement.service.SprintService;

@RestController
@RequestMapping("/api/sprints")
public class SprintController {

    @Autowired
    private SprintService sprintService;

    // ✅ Create Sprint
    @PostMapping
    public Sprint createSprint(@RequestBody Sprint sprint) {
        return sprintService.createSprint(sprint);
    }

    // ✅ Get All Sprints
    @GetMapping
    public List<Sprint> getAllSprints() {
        return sprintService.getAllSprints();
    }

    // ✅ Start Sprint
    @PutMapping("/{sprintId}/start")
    public Sprint startSprint(@PathVariable("sprintId") Long sprintId) {
        return sprintService.startSprint(sprintId);
    }

    // ✅ End Sprint
    @PutMapping("/{sprintId}/end")
    public Sprint endSprint(@PathVariable("sprintId") Long sprintId) {
        return sprintService.endSprint(sprintId);
    }

    // ✅ Assign Task to Sprint
    @PutMapping("/{sprintId}/task/{taskId}")
    public Task assignTaskToSprint(
            @PathVariable("sprintId") Long sprintId,
            @PathVariable("taskId") Long taskId) {

        return sprintService.assignTaskToSprint(sprintId, taskId);
    }
}