package com.amdox.taskmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import com.amdox.taskmanagement.entity.FileAttachment;
import com.amdox.taskmanagement.service.FileAttachmentService;

@RestController
@RequestMapping("/api/files")
public class FileAttachmentController {

    @Autowired
    private FileAttachmentService fileService;

    // ✅ Upload File to Task
    @PostMapping("/upload/{taskId}")
    public ResponseEntity<FileAttachment> uploadFile(
            @PathVariable("taskId") Long taskId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("uploadedBy") String uploadedBy) {

        return ResponseEntity.ok(fileService.uploadFile(taskId, file, uploadedBy));
    }

    // ✅ Get all files by Task
    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<FileAttachment>> getFilesByTask(
            @PathVariable("taskId") Long taskId) {

        return ResponseEntity.ok(fileService.getFilesByTask(taskId));
    }

    
    // ✅ Get file details by ID
    @GetMapping("/{id}")
    public ResponseEntity<FileAttachment> getFileById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(fileService.getFileById(id));
    }

    // ✅ Delete File
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFile(@PathVariable("id") Long id) {
        fileService.deleteFile(id);
        return ResponseEntity.ok("File deleted successfully");
    }
}