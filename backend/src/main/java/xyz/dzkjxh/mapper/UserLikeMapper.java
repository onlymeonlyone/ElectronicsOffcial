package xyz.dzkjxh.mapper;

import xyz.dzkjxh.entity.UserLike;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserLikeMapper extends CrudRepository<UserLike, Long> {
    // 查当前用户是否已点赞（已赞→显示取消按钮，未赞→显示点赞按钮）
    Optional<UserLike> findByTargetTypeAndTargetIdAndUserId(Integer targetType, Long targetId, Long userId);

    // 统计某帖子/评论的点赞总数
    long countByTargetTypeAndTargetId(Integer targetType, Long targetId);

    // 取消点赞（删除点赞记录）
    void deleteByTargetTypeAndTargetIdAndUserId(Integer targetType, Long targetId, Long userId);
}
