package xyz.dzkjxh.service.impl;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import xyz.dzkjxh.dto.CommentRequest;
import xyz.dzkjxh.entity.Comment;
import xyz.dzkjxh.entity.Post;
import xyz.dzkjxh.mapper.CommentMapper;
import xyz.dzkjxh.mapper.PostMapper;
import xyz.dzkjxh.service.CommentService;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentMapper commentMapper;
    private final PostMapper postMapper;

    public CommentServiceImpl(CommentMapper commentMapper, PostMapper postMapper) {
        this.commentMapper = commentMapper;
        this.postMapper = postMapper;
    }

    @Override
    public List<Comment> listComments(Long postId, Sort sort) {
        // 自动加上 is_pinned DESC 置顶优先，再拼接前端传入的排序
        Sort pinnedFirst = Sort.by(Sort.Order.desc("isPinned")).and(sort);
        return commentMapper.findByPostId(postId, pinnedFirst);
    }

    @Override
    public Comment addComment(Long postId, CommentRequest request, Long authorId) {
        postMapper.findById(postId)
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

        if (!post.getAuthorId().equals(userId)) {
            throw new RuntimeException("只有发帖人可置顶评论");
        }

        comment.setIsPinned(!comment.getIsPinned());
        commentMapper.save(comment);
    }
}
