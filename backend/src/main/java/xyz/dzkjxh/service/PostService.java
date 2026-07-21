package xyz.dzkjxh.service;

import xyz.dzkjxh.dto.PostRequest;
import xyz.dzkjxh.dto.PostVO;
import xyz.dzkjxh.entity.Post;
import java.util.List;

public interface PostService {
    List<PostVO> listPosts(String sortField, String sortDir, Long currentUserId);

    List<PostVO> searchPosts(String keyword, String sortField, String sortDir, Long currentUserId);

    PostVO getPost(Long id, Long currentUserId);

    Post createPost(PostRequest request, Long authorId);

    void togglePin(Long postId);

    void deletePost(Long postId, Long userId);
}
