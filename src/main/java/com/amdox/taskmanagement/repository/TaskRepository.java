package com.amdox.taskmanagement.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.amdox.taskmanagement.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUserId(Long userId);

    List<Task> findByStatus(String status);
    List<Task> findBySprintIsNull();

    List<Task> findByDeadline(LocalDate deadline);

    long countByStatus(String status);
}