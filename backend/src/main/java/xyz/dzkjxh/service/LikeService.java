package xyz.dzkjxh.service;

import java.util.Map;

public interface LikeService {
    Map<String, Object> toggleLike(Integer targetType, Long targetId, Long userId);
}
