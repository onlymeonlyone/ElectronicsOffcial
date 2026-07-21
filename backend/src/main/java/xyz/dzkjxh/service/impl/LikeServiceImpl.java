package xyz.dzkjxh.service.impl;

import org.springframework.stereotype.Service;
import xyz.dzkjxh.entity.Comment;
import xyz.dzkjxh.entity.Post;
import xyz.dzkjxh.entity.UserLike;
import xyz.dzkjxh.mapper.CommentMapper;
import xyz.dzkjxh.mapper.PostMapper;
import xyz.dzkjxh.mapper.UserLikeMapper;
import xyz.dzkjxh.service.LikeService;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;

@Service
public class LikeServiceImpl implements LikeService {

    private final UserLikeMapper userLikeMapper;
    private final PostMapper postMapper;
    private final CommentMapper commentMapper;

    public LikeServiceImpl(UserLikeMapper userLikeMapper, PostMapper postMapper, CommentMapper commentMapper) {
        this.userLikeMapper = userLikeMapper;
        this.postMapper = postMapper;
        this.commentMapper = commentMapper;
    }

    @Override
    public Map<String, Object> toggleLike(Integer targetType, Long targetId, Long userId) {
        Optional<UserLike> existing = userLikeMapper
            .findByTargetTypeAndTargetIdAndUserId(targetType, targetId, userId);

        boolean nowLiked;
        if (existing.isPresent()) {
            userLikeMapper.deleteByTargetTypeAndTargetIdAndUserId(targetType, targetId, userId);
            updateCount(targetType, targetId, -1);
            nowLiked = false;
        } else {
            UserLike like = new UserLike(targetType, targetId, userId);
            userLikeMapper.save(like);
            updateCount(targetType, targetId, 1);
            nowLiked = true;
        }

        int likeCount = getLikeCount(targetType, targetId);
        Map<String, Object> result = new HashMap<>();
        result.put("liked", nowLiked);
        result.put("likeCount", likeCount);
        return result;
    }

    private int getLikeCount(Integer targetType, Long targetId) {
        if (targetType == 1) {
            Post post = postMapper.findById(targetId)
                .orElseThrow(() -> new RuntimeException("帖子不存在"));
            return post.getLikeCount();
        } else if (targetType == 2) {
            Comment comment = commentMapper.findById(targetId)
                .orElseThrow(() -> new RuntimeException("评论不存在"));
            return comment.getLikeCount();
        }
        return 0;
    }

    private void updateCount(Integer targetType, Long targetId, int delta) {
        if (targetType == 1) {
            Post post = postMapper.findById(targetId)
                .orElseThrow(() -> new RuntimeException("帖子不存在"));
            post.setLikeCount(post.getLikeCount() + delta);
            postMapper.save(post);
        } else if (targetType == 2) {
            Comment comment = commentMapper.findById(targetId)
                .orElseThrow(() -> new RuntimeException("评论不存在"));
            comment.setLikeCount(comment.getLikeCount() + delta);
            commentMapper.save(comment);
        }
    }
}
