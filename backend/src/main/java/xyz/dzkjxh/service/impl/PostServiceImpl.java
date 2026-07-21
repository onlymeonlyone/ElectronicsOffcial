package xyz.dzkjxh.service.impl;

import org.springframework.stereotype.Service;
import xyz.dzkjxh.dto.PostRequest;
import xyz.dzkjxh.dto.PostVO;
import xyz.dzkjxh.entity.AllUser;
import xyz.dzkjxh.entity.Post;
import xyz.dzkjxh.mapper.PostMapper;
import xyz.dzkjxh.mapper.UserMapper;
import xyz.dzkjxh.mapper.UserLikeMapper;
import xyz.dzkjxh.mapper.CommentMapper;
import xyz.dzkjxh.service.PostService;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class PostServiceImpl implements PostService {
    private final PostMapper postMapper;
    private final UserMapper userMapper;
    private final UserLikeMapper userLikeMapper;
    private final CommentMapper commentMapper;

    public PostServiceImpl(PostMapper postMapper, UserMapper userMapper, UserLikeMapper userLikeMapper, CommentMapper commentMapper) {
        this.postMapper = postMapper;
        this.userMapper = userMapper;
        this.userLikeMapper = userLikeMapper;
        this.commentMapper = commentMapper;
    }

    private PostVO toVO(Post post, Long currentUserId, int actualCommentCount) {
        PostVO vo = new PostVO();
        vo.setId(post.getId());
        vo.setTitle(post.getTitle());
        vo.setContent(post.getContent());
        vo.setAuthorId(post.getAuthorId());
        vo.setIsPinned(post.getIsPinned());
        vo.setLikeCount(post.getLikeCount());
        vo.setCommentCount(actualCommentCount);
        vo.setCreatedAt(post.getCreatedAt());
        vo.setUpdatedAt(post.getUpdatedAt());
        AllUser author = userMapper.findById(post.getAuthorId()).orElse(null);
        if (author != null) {
            vo.setAuthorName(author.getNickname() != null && !author.getNickname().isBlank()
                    ? author.getNickname() : author.getUsername());
        } else {
            vo.setAuthorName("未知用户");
        }
        if (currentUserId != null) {
            vo.setLiked(userLikeMapper.findByTargetTypeAndTargetIdAndUserId(1, post.getId(), currentUserId).isPresent());
        }
        return vo;
    }

    private List<PostVO> sortAndMap(List<Post> list, String sortField, String sortDir, Long currentUserId) {
        Map<Long, Integer> actualCommentCounts = new HashMap<>();
        for (Post p : list) {
            actualCommentCounts.put(p.getId(), (int) commentMapper.countByPostId(p.getId()));
        }

        Comparator<Post> pinnedCmp = (a, b) -> {
            boolean pa = a.getIsPinned() != null && a.getIsPinned();
            boolean pb = b.getIsPinned() != null && b.getIsPinned();
            return Boolean.compare(pb, pa);
        };

        Comparator<Post> fieldCmp;
        switch (sortField) {
            case "likeCount":
                fieldCmp = Comparator.comparing(p -> p.getLikeCount() != null ? p.getLikeCount() : 0);
                break;
            case "commentCount":
                fieldCmp = Comparator.comparing(p -> actualCommentCounts.getOrDefault(p.getId(), 0));
                break;
            default:
                fieldCmp = Comparator.comparing(Post::getCreatedAt,
                        Comparator.nullsLast(Comparator.naturalOrder()));
        }

        Comparator<Post> combined = pinnedCmp.thenComparing(
                "asc".equalsIgnoreCase(sortDir) ? fieldCmp : fieldCmp.reversed());

        return list.stream().sorted(combined)
                .map(p -> toVO(p, currentUserId, actualCommentCounts.getOrDefault(p.getId(), 0)))
                .collect(Collectors.toList());
    }

    @Override
    public List<PostVO> listPosts(String sortField, String sortDir, Long currentUserId) {
        List<Post> all = StreamSupport.stream(postMapper.findAll().spliterator(), false)
                .collect(Collectors.toList());
        return sortAndMap(all, sortField, sortDir, currentUserId);
    }

    @Override
    public List<PostVO> searchPosts(String keyword, String sortField, String sortDir, Long currentUserId) {
        List<Post> results = postMapper.searchByTitleOrContent(keyword);
        return sortAndMap(results, sortField, sortDir, currentUserId);
    }

    @Override
    public PostVO getPost(Long id, Long currentUserId) {
        Post post = postMapper.findById(id)
            .orElseThrow(() -> new RuntimeException("帖子不存在"));
        return toVO(post, currentUserId, (int) commentMapper.countByPostId(id));
    }

    @Override
    public Post createPost(PostRequest request, Long authorId) {
        Post post = new Post(request.getTitle(), request.getContent(), authorId);
        return postMapper.save(post);
    }

    @Override
    public void togglePin(Long postId) {
        Post post = postMapper.findById(postId)
            .orElseThrow(() -> new RuntimeException("帖子不存在"));
        post.setIsPinned(!post.getIsPinned());
        postMapper.save(post);
    }

    @Override
    public void deletePost(Long postId, Long userId) {
        Post post = postMapper.findById(postId)
            .orElseThrow(() -> new RuntimeException("帖子不存在"));
        AllUser user = userMapper.findById(userId)
            .orElseThrow(() -> new RuntimeException("用户不存在"));
        if (!post.getAuthorId().equals(userId) && !"ADMIN".equals(user.getRole())) {
            throw new RuntimeException("无权限删除该帖子");
        }
        postMapper.delete(post);
    }
}
