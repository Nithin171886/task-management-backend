package com.amdox.taskmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.amdox.taskmanagement.dto.CommentRequest;
import com.amdox.taskmanagement.entity.Comment;
import com.amdox.taskmanagement.service.CommentService;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    // ✅ Add comment
    @PostMapping("/task/{taskId}")
    public Comment addComment(
            @PathVariable Long taskId,
            @RequestBody CommentRequest request,
            Authentication authentication
    ) {
        String email = authentication.getName();
        return commentService.addComment(taskId, email, request.getContent());
    }

    // ✅ Get comments
    @GetMapping("/task/{taskId}")
    public List<Comment> getComments(@PathVariable Long taskId) {
        return commentService.getCommentsByTask(taskId);
    }

    // ✅ Edit comment
    @PutMapping("/{commentId}")
    public Comment updateComment(
            @PathVariable Long commentId,
            @RequestBody CommentRequest request,
            Authentication authentication
    ) {
        String email = authentication.getName();
        return commentService.updateComment(commentId, email, request.getContent());
    }

    // ✅ Delete comment
    @DeleteMapping("/{commentId}")
    public String deleteComment(
            @PathVariable Long commentId,
            Authentication authentication
    ) {
        String email = authentication.getName();
        commentService.deleteComment(commentId, email);
        return "Comment deleted successfully";
    }
}