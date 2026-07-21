package xyz.dzkjxh.controller;

import org.springframework.web.bind.annotation.*;
import xyz.dzkjxh.dto.CommentRequest;
import xyz.dzkjxh.dto.Result;
import xyz.dzkjxh.entity.Comment;
import xyz.dzkjxh.service.CommentService;

@RestController
@RequestMapping("/api/posts/{postId}/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public Result listComments(
            @PathVariable Long postId,
            @RequestParam(defaultValue = "createdAt") String sortField,
            @RequestParam(defaultValue = "desc") String sortDir,
            @RequestAttribute(value = "userId", required = false) Long currentUserId) {
        return Result.success(commentService.listComments(postId, sortField, sortDir, currentUserId));
    }

    @PostMapping
    public Result addComment(
            @PathVariable Long postId,
            @RequestBody CommentRequest request,
            @RequestAttribute Long userId) {
        Comment comment = commentService.addComment(postId, request, userId);
        return Result.success(comment);
    }

    @PutMapping("/{commentId}/pin")
    public Result togglePin(
            @PathVariable Long postId,
            @PathVariable Long commentId,
            @RequestAttribute Long userId) {
        commentService.togglePin(commentId, userId);
        return Result.success(null);
    }

    @DeleteMapping("/{commentId}")
    public Result deleteComment(
            @PathVariable Long postId,
            @PathVariable Long commentId,
            @RequestAttribute Long userId) {
        commentService.deleteComment(commentId, userId);
        return Result.success(null);
    }
}
