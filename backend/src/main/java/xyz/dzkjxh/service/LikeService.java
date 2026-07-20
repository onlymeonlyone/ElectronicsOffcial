package xyz.dzkjxh.service;

public interface LikeService {
    // 切换点赞/取消赞（targetType: 1=帖子, 2=评论）
    void toggleLike(Integer targetType, Long targetId, Long userId);
}
