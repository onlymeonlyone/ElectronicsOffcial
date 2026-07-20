package xyz.dzkjxh.mapper;

import xyz.dzkjxh.entity.Post;
import org.springframework.data.domain.Sort;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PostMapper extends CrudRepository<Post, Long>, PagingAndSortingRepository<Post, Long> {

    // 标题或内容模糊搜索，支持动态排序
    @Query("SELECT * FROM post WHERE title LIKE '%' || :keyword || '%' OR content LIKE '%' || :keyword || '%'")
    List<Post> searchByTitleOrContent(@Param("keyword") String keyword, Sort sort);
}
