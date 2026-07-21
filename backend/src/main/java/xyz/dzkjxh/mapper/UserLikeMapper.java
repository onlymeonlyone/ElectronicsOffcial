package xyz.dzkjxh.mapper;

import xyz.dzkjxh.entity.UserLike;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserLikeMapper extends CrudRepository<UserLike, Long> {
    // 查当前用户是否已点赞（已赞显示取消按钮，未赞显示点赞按钮）
    Optional<UserLike> findByTargetTypeAndTargetIdAndUserId(Integer targetType, Long targetId, Long userId);

    void deleteByTargetTypeAndTargetIdAndUserId(Integer targetType, Long targetId, Long userId);
}
