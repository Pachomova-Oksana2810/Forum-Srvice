package cohort_65.java.forumservice.post.service;

import cohort_65.java.forumservice.post.dto.NewPostDto;
import cohort_65.java.forumservice.post.dto.PostDto;
import cohort_65.java.forumservice.post.dto.CommentDto;

import java.time.LocalDateTime;
import java.util.List;

public interface PostService {
    PostDto addNewPost (NewPostDto newPostDto, String author);
    PostDto findPostById(String id);
    List<PostDto> findPostsByAuthor(String author);
    List<PostDto> findPostsByTags(List<String> tags);
    List<PostDto> findPostsByPeriod(LocalDateTime from, LocalDateTime to);
    List<PostDto> getAllPosts();
    PostDto addLike(String id);
    PostDto addComment(String id, CommentDto commentDto);
    void deletePost(String id);
    PostDto updatePost(String id, NewPostDto updateDto);
    boolean isOwner(String postId, String username);
}
