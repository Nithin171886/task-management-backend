package com.amdox.taskmanagement.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amdox.taskmanagement.entity.Sprint;
import com.amdox.taskmanagement.entity.Task;
import com.amdox.taskmanagement.repository.SprintRepository;
import com.amdox.taskmanagement.repository.TaskRepository;

@Service
public class SprintService {

    @Autowired
    private SprintRepository sprintRepository;

    @Autowired
    private TaskRepository taskRepository;

    // ✅ Create Sprint
    public Sprint createSprint(Sprint sprint) {
        sprint.setSprintStatus("PLANNED");
        return sprintRepository.save(sprint);
    }

    // ✅ Start Sprint
    public Sprint startSprint(Long sprintId) {

        Sprint sprint = sprintRepository.findById(sprintId).orElse(null);

        if (sprint != null && sprint.getSprintStatus().equals("PLANNED")) {

            sprint.setSprintStatus("ACTIVE");

            if (sprint.getStartDate() == null) {
                sprint.setStartDate(LocalDateTime.now());
            }

            return sprintRepository.save(sprint);
        }

        return null;
    }

    // ✅ End Sprint
    public Sprint endSprint(Long sprintId) {

        Sprint sprint = sprintRepository.findById(sprintId).orElse(null);

        if (sprint != null) {

            sprint.setSprintStatus("COMPLETED");

            if (sprint.getEndDate() == null) {
                sprint.setEndDate(LocalDateTime.now());
            }

            return sprintRepository.save(sprint);
        }

        return null;
    }

    // ✅ Assign Task to Sprint
    public Task assignTaskToSprint(Long sprintId, Long taskId) {

        Sprint sprint = sprintRepository.findById(sprintId).orElse(null);
        Task task = taskRepository.findById(taskId).orElse(null);

        if (sprint != null && task != null) {

            task.setSprint(sprint);
            return taskRepository.save(task);
        }

        return null;
    }

	public List<Sprint> getAllSprints() {
		// TODO Auto-generated method stub
		return null;
	}
}