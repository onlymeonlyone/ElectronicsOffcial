package xyz.dzkjxh.mapper;

import xyz.dzkjxh.entity.AllUser;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserMapper extends CrudRepository<AllUser, Long> {
    Optional<AllUser> findByUsername(String username);
}
