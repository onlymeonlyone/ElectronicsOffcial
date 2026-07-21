package xyz.dzkjxh.mapper;

import xyz.dzkjxh.entity.Comment;
import org.springframework.data.domain.Sort;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CommentMapper extends CrudRepository<Comment, Long>, PagingAndSortingRepository<Comment, Long> {
    List<Comment> findByPostId(Long postId, Sort sort);

    @Query("SELECT COUNT(*) FROM comment WHERE post_id = :postId")
    long countByPostId(@Param("postId") Long postId);
}
