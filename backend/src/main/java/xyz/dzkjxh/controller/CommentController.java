package xyz.dzkjxh.controller;

import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import xyz.dzkjxh.dto.CommentRequest;
import xyz.dzkjxh.dto.Result;
import xyz.dzkjxh.entity.Comment;
import xyz.dzkjxh.service.CommentService;
import java.util.List;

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
            @RequestParam(defaultValue = "createdAt,desc") String sort) {
        String[] p = sort.split(",");
        Sort sorting = "asc".equalsIgnoreCase(p.length > 1 ? p[1] : "")
                ? Sort.by(Sort.Order.asc(p[0]))
                : Sort.by(Sort.Order.desc(p[0]));

        List<Comment> comments = commentService.listComments(postId, sorting);
        return Result.success(comments);
    }

    @PostMapping
    public Result addComment(
            @PathVariable Long postId,
            @RequestBody CommentRequest request,
            @RequestAttribute Long userId) {
        return Result.success(commentService.addComment(postId, request, userId));
    }

    @PutMapping("/{commentId}/pin")
    public Result togglePin(
            @PathVariable Long postId,
            @PathVariable Long commentId,
            @RequestAttribute Long userId) {
        commentService.togglePin(commentId, userId);
        return Result.success(null);
    }
}
