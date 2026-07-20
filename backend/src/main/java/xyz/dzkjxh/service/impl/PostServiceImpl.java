package xyz.dzkjxh.service.impl;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import xyz.dzkjxh.dto.PostRequest;
import xyz.dzkjxh.entity.Post;
import xyz.dzkjxh.mapper.PostMapper;
import xyz.dzkjxh.service.PostService;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {
    private final PostMapper postMapper;

    public PostServiceImpl(PostMapper postMapper) {
        this.postMapper = postMapper;
    }

    @Override
    public List<Post> listPosts(Sort sort) {
        return (List<Post>) postMapper.findAll(sort);
    }

    @Override
    public List<Post> searchPosts(String keyword, Sort sort) {
        return postMapper.searchByTitleOrContent(keyword, sort);
    }

    @Override
    public Post getPost(Long id) {
        return postMapper.findById(id)
            .orElseThrow(() -> new RuntimeException("帖子不存在"));
    }

    @Override
    public Post createPost(PostRequest request, Long authorId) {
        Post post = new Post(request.getTitle(), request.getContent(), authorId);
        return postMapper.save(post);
    }

    @Override
    public void togglePin(Long postId) {
        Post post = getPost(postId);
        post.setIsPinned(!post.getIsPinned());
        postMapper.save(post);
    }
}
