package xyz.dzkjxh.service;

import xyz.dzkjxh.dto.CommentRequest;
import xyz.dzkjxh.dto.CommentVO;
import xyz.dzkjxh.entity.Comment;
import java.util.List;

public interface CommentService {
    List<CommentVO> listComments(Long postId, String sortField, String sortDir, Long currentUserId);

    Comment addComment(Long postId, CommentRequest request, Long authorId);

    void togglePin(Long commentId, Long userId);

    void deleteComment(Long commentId, Long userId);
}
