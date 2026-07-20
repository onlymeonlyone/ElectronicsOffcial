package xyz.dzkjxh.service;

import xyz.dzkjxh.dto.PostRequest;
import xyz.dzkjxh.entity.Post;
import org.springframework.data.domain.Sort;
import java.util.List;

public interface PostService {
    // 查全部帖子，支持动态排序
    List<Post> listPosts(Sort sort);

    // 按标题模糊搜索，支持动态排序
    List<Post> searchPosts(String keyword, Sort sort);

    // 查单个帖子详情
    Post getPost(Long id);

    // 创建帖子
    Post createPost(PostRequest request, Long authorId);

    // 切换置顶（仅管理员）
    void togglePin(Long postId);
}