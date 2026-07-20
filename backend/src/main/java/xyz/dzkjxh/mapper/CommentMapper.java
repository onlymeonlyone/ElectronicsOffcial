package xyz.dzkjxh.mapper;

import xyz.dzkjxh.entity.Comment;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CommentMapper extends CrudRepository<Comment, Long>, PagingAndSortingRepository<Comment, Long> {
    // 查询某帖子的评论列表，支持按时间/点赞数动态排序
    List<Comment> findByPostId(Long postId, Sort sort);
}
