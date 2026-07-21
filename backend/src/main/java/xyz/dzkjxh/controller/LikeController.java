package xyz.dzkjxh.controller;

import org.springframework.web.bind.annotation.*;
import xyz.dzkjxh.dto.Result;
import xyz.dzkjxh.service.LikeService;
import java.util.Map;

@RestController
@RequestMapping("/api/likes")
public class LikeController {

    private final LikeService likeService;

    public LikeController(LikeService likeService) {
        this.likeService = likeService;
    }

    @PostMapping
    public Result toggleLike(
            @RequestParam Integer targetType,
            @RequestParam Long targetId,
            @RequestAttribute Long userId) {
        Map<String, Object> result = likeService.toggleLike(targetType, targetId, userId);
        return Result.success(result);
    }
}
