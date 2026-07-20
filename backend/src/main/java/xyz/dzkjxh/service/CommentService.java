package xyz.dzkjxh.service;

import xyz.dzkjxh.dto.CommentRequest;
import xyz.dzkjxh.entity.Comment;
import org.springframework.data.domain.Sort;
import java.util.List;

public interface CommentService {
    // 查某帖子的评论列表，置顶评论永远在最前，其余按传入排序
    List<Comment> listComments(Long postId, Sort sort);

    // 添加评论
    Comment addComment(Long postId, CommentRequest request, Long authorId);

    // 置顶/取消置顶评论（仅发帖人有权限）
    void togglePin(Long commentId, Long userId);
}
