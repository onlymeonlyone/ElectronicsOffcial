package xyz.dzkjxh.mapper;

import xyz.dzkjxh.entity.AllUser;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface UserMapper extends CrudRepository<AllUser, Long> {
    // 根据用户名精确查询（登录时验证密码 + 注册时查重）
    Optional<AllUser> findByUsername(String username);

    // 根据用户名模糊搜索（搜索用户功能）
    List<AllUser> findByUsernameContaining(String keyword);
}
