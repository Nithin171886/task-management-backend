package com.amdox.taskmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.amdox.taskmanagement.entity.FileAttachment;

@Repository
public interface FileAttachmentRepository extends JpaRepository<FileAttachment, Long> {

    // ✅ Get all files for a task
    List<FileAttachment> findByTaskId(Long taskId);
}