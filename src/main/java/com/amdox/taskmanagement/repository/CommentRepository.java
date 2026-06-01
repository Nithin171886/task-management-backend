package com.amdox.taskmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.amdox.taskmanagement.entity.Comment;
import com.amdox.taskmanagement.entity.Task;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    // ✅ Get all comments for a task
    List<Comment> findByTaskId(Long taskId);

	List<Comment> findByTaskOrderByCreatedAtDesc(Task task);
}