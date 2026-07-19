package xyz.dzkjxh.mapper;

import xyz.dzkjxh.entity.Post;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PostMapper extends PagingAndSortingRepository<Post, Long> {
    // 根据标题模糊搜索，支持动态排序（论坛搜索框）
    List<Post> findByTitleContaining(String keyword, Sort sort);
}
