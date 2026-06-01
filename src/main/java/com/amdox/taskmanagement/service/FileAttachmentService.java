package com.amdox.taskmanagement.service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.amdox.taskmanagement.entity.FileAttachment;
import com.amdox.taskmanagement.entity.Task;
import com.amdox.taskmanagement.repository.FileAttachmentRepository;
import com.amdox.taskmanagement.repository.TaskRepository;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

@Service
public class FileAttachmentService {

    @Autowired
    private Cloudinary cloudinary;

    @Autowired
    private FileAttachmentRepository fileRepo;

    @Autowired
    private TaskRepository taskRepository;

    // ✅ Upload file for Task
    public FileAttachment uploadFile(Long taskId, MultipartFile file, String uploadedBy) {

        validateFile(file);

        Task task = taskRepository.findById(taskId).orElse(null);

        if (task == null) {
            throw new RuntimeException("Task not found");
        }

        try {
            Map uploadResult = cloudinary.uploader().upload(
                    file.getBytes(),
                    ObjectUtils.asMap("resource_type", "auto")
            );

            FileAttachment attachment = new FileAttachment();

            attachment.setTask(task);
            attachment.setFileName(file.getOriginalFilename());
            attachment.setContentType(file.getContentType());
            attachment.setSizeBytes(file.getSize());
            attachment.setFileUrl(uploadResult.get("secure_url").toString());
            attachment.setCloudId(uploadResult.get("public_id").toString());
            attachment.setUploadedBy(uploadedBy);

            return fileRepo.save(attachment);

        } catch (Exception e) {
            throw new RuntimeException("File upload failed");
        }
    }

    // ✅ Get files by Task
    public List<FileAttachment> getFilesByTask(Long taskId) {
        return fileRepo.findByTaskId(taskId);
    }

    // ✅ Get file by ID
    public FileAttachment getFileById(Long id) {
        return fileRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found"));
    }

    // ✅ Delete file
    public void deleteFile(Long id) {

        FileAttachment file = getFileById(id);

        try {
            cloudinary.uploader().destroy(
                    file.getCloudId(),
                    ObjectUtils.asMap("resource_type", "auto")
            );

            fileRepo.delete(file);

        } catch (Exception e) {
            throw new RuntimeException("Delete failed");
        }
    }

    // ✅ File Validation
    private void validateFile(MultipartFile file) {

        if (file.isEmpty()) {
            throw new RuntimeException("File cannot be empty");
        }

        long MAX_SIZE = 5 * 1024 * 1024; // 5MB

        if (file.getSize() > MAX_SIZE) {
            throw new RuntimeException("Max file size is 5MB");
        }

        List<String> allowedTypes = Arrays.asList(
                "image/png",
                "image/jpeg",
                "application/pdf",
                "text/plain"
        );

        if (!allowedTypes.contains(file.getContentType())) {
            throw new RuntimeException("Invalid file type");
        }
    }
}