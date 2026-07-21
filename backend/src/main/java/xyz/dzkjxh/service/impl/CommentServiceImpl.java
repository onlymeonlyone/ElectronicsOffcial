package xyz.dzkjxh.service.impl;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import xyz.dzkjxh.dto.CommentRequest;
import xyz.dzkjxh.dto.CommentVO;
import xyz.dzkjxh.entity.AllUser;
import xyz.dzkjxh.entity.Comment;
import xyz.dzkjxh.entity.Post;
import xyz.dzkjxh.mapper.CommentMapper;
import xyz.dzkjxh.mapper.PostMapper;
import xyz.dzkjxh.mapper.UserMapper;
import xyz.dzkjxh.mapper.UserLikeMapper;
import xyz.dzkjxh.service.CommentService;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentMapper commentMapper;
    private final PostMapper postMapper;
    private final UserMapper userMapper;
    private final UserLikeMapper userLikeMapper;

    public CommentServiceImpl(CommentMapper commentMapper, PostMapper postMapper, UserMapper userMapper, UserLikeMapper userLikeMapper) {
        this.commentMapper = commentMapper;
        this.postMapper = postMapper;
        this.userMapper = userMapper;
        this.userLikeMapper = userLikeMapper;
    }

    private CommentVO toVO(Comment c, long floor, Long currentUserId) {
        CommentVO vo = new CommentVO();
        vo.setId(c.getId());
        vo.setContent(c.getContent());
        vo.setPostId(c.getPostId());
        vo.setAuthorId(c.getAuthorId());
        vo.setFloorNumber((int) floor);
        vo.setIsPinned(c.getIsPinned());
        vo.setLikeCount(c.getLikeCount());
        vo.setCreatedAt(c.getCreatedAt());
        AllUser author = userMapper.findById(c.getAuthorId()).orElse(null);
        if (author != null) {
            vo.setAuthorName(author.getNickname() != null && !author.getNickname().isBlank()
                    ? author.getNickname() : author.getUsername());
        } else {
            vo.setAuthorName("未知用户");
        }
        if (currentUserId != null) {
            vo.setLiked(userLikeMapper.findByTargetTypeAndTargetIdAndUserId(2, c.getId(), currentUserId).isPresent());
        }
        return vo;
    }

    @Override
    public List<CommentVO> listComments(Long postId, String sortField, String sortDir, Long currentUserId) {
        List<Comment> comments = commentMapper.findByPostId(postId, Sort.unsorted());

        Comparator<Comment> pinnedCmp = (a, b) -> {
            boolean pa = a.getIsPinned() != null && a.getIsPinned();
            boolean pb = b.getIsPinned() != null && b.getIsPinned();
            return Boolean.compare(pb, pa);
        };

        Comparator<Comment> fieldCmp;
        switch (sortField) {
            case "likeCount":
                fieldCmp = Comparator.comparing(c -> c.getLikeCount() != null ? c.getLikeCount() : 0);
                break;
            default:
                fieldCmp = Comparator.comparing(Comment::getCreatedAt,
                        Comparator.nullsLast(Comparator.naturalOrder()));
        }

        Comparator<Comment> combined = pinnedCmp.thenComparing(
                "asc".equalsIgnoreCase(sortDir) ? fieldCmp : fieldCmp.reversed());

        List<Comment> sorted = comments.stream().sorted(combined).collect(Collectors.toList());

        // 按创建时间升序计算楼层（不受排序影响）
        List<Comment> byTime = new ArrayList<>(comments);
        byTime.sort(Comparator.comparing(Comment::getCreatedAt,
                Comparator.nullsLast(Comparator.naturalOrder())));

        return sorted.stream()
                .map(c -> {
                    long floor = 1;
                    for (int i = 0; i < byTime.size(); i++) {
                        if (byTime.get(i).getId().equals(c.getId())) {
                            floor = i + 1;
                            break;
                        }
                    }
                    return toVO(c, floor, currentUserId);
                })
                .collect(Collectors.toList());
    }

    @Override
    public Comment addComment(Long postId, CommentRequest request, Long authorId) {
        Post post = postMapper.findById(postId)
            .orElseThrow(() -> new RuntimeException("帖子不存在"));

        Comment comment = new Comment(request.getContent(), postId, authorId);
        return commentMapper.save(comment);
    }

    @Override
    public void togglePin(Long commentId, Long userId) {
        Comment comment = commentMapper.findById(commentId)
            .orElseThrow(() -> new RuntimeException("评论不存在"));

        Post post = postMapper.findById(comment.getPostId())
            .orElseThrow(() -> new RuntimeException("帖子不存在"));

        AllUser user = userMapper.findById(userId)
            .orElseThrow(() -> new RuntimeException("用户不存在"));

        if (!post.getAuthorId().equals(userId) && !"ADMIN".equals(user.getRole())) {
            throw new RuntimeException("只有发帖人或管理员可置顶评论");
        }

        comment.setIsPinned(!comment.getIsPinned());
        commentMapper.save(comment);
    }

    @Override
    public void deleteComment(Long commentId, Long userId) {
        Comment comment = commentMapper.findById(commentId)
            .orElseThrow(() -> new RuntimeException("评论不存在"));

        Post post = postMapper.findById(comment.getPostId())
            .orElseThrow(() -> new RuntimeException("帖子不存在"));

        AllUser user = userMapper.findById(userId)
            .orElseThrow(() -> new RuntimeException("用户不存在"));

        if (!comment.getAuthorId().equals(userId) && !"ADMIN".equals(user.getRole())) {
            throw new RuntimeException("无权限删除该评论");
        }

        commentMapper.delete(comment);
    }
}
