package xyz.dzkjxh.controller;

import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import xyz.dzkjxh.dto.PostRequest;
import xyz.dzkjxh.dto.Result;
import xyz.dzkjxh.entity.Post;
import xyz.dzkjxh.service.PostService;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public Result listPosts(
            @RequestParam(defaultValue = "createdAt,desc") String sort,
            @RequestParam(required = false) String title) {
        String[] p = sort.split(",");
        Sort sorting = "asc".equalsIgnoreCase(p.length > 1 ? p[1] : "")
                ? Sort.by(Sort.Order.asc(p[0]))
                : Sort.by(Sort.Order.desc(p[0]));

        if (title != null && !title.isBlank())
            return Result.success(postService.searchPosts(title, sorting));

        return Result.success(postService.listPosts(sorting));
    }

    @GetMapping("/{id}")
    public Result getPost(@PathVariable Long id) {
        return Result.success(postService.getPost(id));
    }

    @PostMapping
    public Result createPost(
            @RequestBody PostRequest request,
            @RequestAttribute Long userId) {
        return Result.success(postService.createPost(request, userId));
    }

    @PutMapping("/{id}/pin")
    public Result togglePin(@PathVariable Long id) {
        postService.togglePin(id);
        return Result.success(null);
    }
}
