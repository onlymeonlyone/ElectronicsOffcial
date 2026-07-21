package xyz.dzkjxh.controller;

import org.springframework.web.bind.annotation.*;
import xyz.dzkjxh.dto.PostRequest;
import xyz.dzkjxh.dto.Result;
import xyz.dzkjxh.entity.AllUser;
import xyz.dzkjxh.entity.Post;
import xyz.dzkjxh.mapper.UserMapper;
import xyz.dzkjxh.service.PostService;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;
    private final UserMapper userMapper;

    public PostController(PostService postService, UserMapper userMapper) {
        this.postService = postService;
        this.userMapper = userMapper;
    }

    @GetMapping
    public Result listPosts(
            @RequestParam(defaultValue = "createdAt") String sortField,
            @RequestParam(defaultValue = "desc") String sortDir,
            @RequestParam(required = false) String title,
            @RequestAttribute(value = "userId", required = false) Long currentUserId) {

        if (title != null && !title.isBlank())
            return Result.success(postService.searchPosts(title, sortField, sortDir, currentUserId));

        return Result.success(postService.listPosts(sortField, sortDir, currentUserId));
    }

    @GetMapping("/{id}")
    public Result getPost(
            @PathVariable Long id,
            @RequestAttribute(value = "userId", required = false) Long currentUserId) {
        return Result.success(postService.getPost(id, currentUserId));
    }

    @PostMapping
    public Result createPost(
            @RequestBody PostRequest request,
            @RequestAttribute Long userId) {
        Post post = postService.createPost(request, userId);
        return Result.success(postService.getPost(post.getId(), userId));
    }

    @PutMapping("/{id}/pin")
    public Result togglePin(
            @PathVariable Long id,
            @RequestAttribute Long userId) {
        AllUser user = userMapper.findById(userId)
            .orElseThrow(() -> new RuntimeException("用户不存在"));
        if (!"ADMIN".equals(user.getRole())) {
            throw new RuntimeException("仅管理员可置顶帖子");
        }
        postService.togglePin(id);
        return Result.success(null);
    }

    @DeleteMapping("/{id}")
    public Result deletePost(
            @PathVariable Long id,
            @RequestAttribute Long userId) {
        postService.deletePost(id, userId);
        return Result.success(null);
    }
}
