package com.amdox.taskmanagement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ Unified field name (better than content/message confusion)
    @Column(length = 1000)
    private String message;

    private LocalDateTime createdAt;

    // ✅ Many Comments → One Task
    @ManyToOne
    @JoinColumn(name = "task_id")
    @JsonIgnore   // prevents infinite recursion
    private Task task;

    // ✅ Many Comments → One User
    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore   // prevents infinite recursion
    private User user;

    // ✅ Auto timestamp
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // 🔹 Constructors
    public Comment() {}

    public Comment(String message, Task task, User user) {
        this.message = message;
        this.task = task;
        this.user = user;
    }

    // 🔹 Getters & Setters

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}